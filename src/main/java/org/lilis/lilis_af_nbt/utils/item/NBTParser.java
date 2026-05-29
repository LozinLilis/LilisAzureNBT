package org.lilis.lilis_af_nbt.utils.item;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.lilis.lilis_af_nbt.Main;
import org.lilis.lilis_af_nbt.task.KeyExposeTask;
import org.lilis.lilis_af_nbt.utils.KeyReader;
import org.lozin.lilislib.nbtapi.NBTItem;
import org.lozin.lilislib.tool.item.NBTFac;
import org.lozin.lilislib.tool.string.Mesa;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class NBTParser {
	// 配置常量
	public static final int groupSplit = 10;
	public static final String handledValue = "handled";
	private static final String azurePrefix = "AzureFlow.data.";
	private static final String handledKey = "lan.update";
	// 高性能线程池
	private static final ExecutorService PROCESSOR = Executors.newWorkStealingPool();
	// 键映射缓存
	private static final Map<String, String> KEY_CACHE = new ConcurrentHashMap<>();
	private static List<Map.Entry<String, String>> kvList;
	
	// 初始化键映射缓存
	static {
		Runtime.getRuntime().addShutdownHook(new Thread(PROCESSOR::shutdown));
	}
	
	public static void markAllEntityItems (Player player, boolean safe) {
		double r = KeyExposeTask.radius <= 0 ? 5 : KeyExposeTask.radius;
		Bukkit.getScheduler().runTask(Main.i, () -> {
			List<Item> items = player.getWorld().getNearbyEntities(player.getLocation(), r, r, r)
					                   .stream()
					                   .filter(Item.class::isInstance)
					                   .map(Item.class::cast)
					                   .collect(Collectors.toList());
			
			if ( items.isEmpty() ) return;
			
			CompletableFuture<?>[] futures = items.stream()
					                                 .map(item -> CompletableFuture.runAsync(() -> processItem(item, safe), PROCESSOR))
					                                 .toArray(CompletableFuture[]::new);
			
			CompletableFuture.allOf(futures).join();
		});
	}
	
	public static Item processItem (Item item, boolean safe) {
		ItemStack original = item.getItemStack();
		ItemStack marked;
		if ( safe ) {
			marked = safeMark(original, null);
		}
		else {
			marked = forceMark(original, null);
		}
		if ( marked != original ) {
			Bukkit.getScheduler().runTask(Main.i, () -> {
				item.setItemStack(marked);
				if ( Main.isDebug() ) {
					Bukkit.broadcastMessage(new NBTItem(marked).getCompound() + "");
				}
			});
		}
		return item;
	}
	
	public static ItemStack safeMark (ItemStack item, CommandSender sender) {
		if ( item == null || item.getType().isAir() ) return item;
		if ( NBTFac.hasCompound(item, handledKey) ) return item;
		return forceMark(item, sender);
	}
	
	public static ItemStack forceMark (ItemStack item, CommandSender sender) {
		if ( item == null || item.getType().isAir() ) return item;
		
		for ( Map.Entry<String, String> kv : kvList ) {
			String key = kv.getKey();
			String pre = NBTFac.getCompound(item, azurePrefix + key);
			if ( pre == null || pre.isEmpty() ) {
				continue;
			}
			String exposedKey = kv.getValue();
			String value = NBTFac.getCompound(item, azurePrefix + key);
			
			// 使用缓存键映射
			String cacheKey = key + "->" + exposedKey;
			KEY_CACHE.computeIfAbsent(cacheKey, k -> exposedKey);
			
			item = NBTFac.setCompound(item, exposedKey, value);
			
			if ( sender != null ) {
				Mesa.send(sender, "&7[&bLAN&7] &f已暴露 &7" + "<AF>." + "&9" + key +
						                  " &f→ &e" + exposedKey + " &6(" + value + ")");
				if ( Main.isDebug() ) {
					Mesa.send(sender, new NBTItem(item).getCompound() + "");
				}
			}
			
		}
		return NBTFac.setCompound(item, handledKey, handledValue);
	}
	
	private static String getRealAzureKey (String key) {
		return KEY_CACHE.computeIfAbsent(key, k -> {
			String prefix = "data:";
			return k.startsWith(prefix) ? k.substring(prefix.length()) : k;
		});
	}
	
	public static void markAllBagItems (Player player, boolean msg, boolean safe) {
		CompletableFuture.runAsync(() -> {
			player.getInventory().forEach(item -> {
				if ( item != null && ! item.getType().isAir() ) {
					ItemStack marked;
					if ( safe ) {
						marked = safeMark(item, msg ? player : null);
					}
					else {
						marked = forceMark(item, msg ? player : null);
					}
					if ( marked != item ) {
						Bukkit.getScheduler().runTask(Main.i, () -> {
							int slot = player.getInventory().first(item);
							if ( slot != - 1 ) {
								player.getInventory().setItem(slot, marked);
							}
						});
					}
				}
			});
		}, PROCESSOR);
	}
	
	public static void init () {
		kvList = KeyReader.get();
		kvList.forEach(kv -> {
			String cacheKey = kv.getKey() + "->" + kv.getValue();
			KEY_CACHE.put(cacheKey, kv.getValue());
		});
	}
}