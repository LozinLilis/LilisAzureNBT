package org.lilis.lilis_af_nbt.event;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.inventory.ItemStack;
import org.lilis.lilis_af_nbt.Main;
import org.lilis.lilis_af_nbt.utils.item.NBTParser;

public class UpdateListener implements Listener {
	@EventHandler
	public void onItemPickup (PlayerPickupItemEvent e) {
		Player player = e.getPlayer();
		Bukkit.getScheduler().runTaskLater(Main.i, () -> {
			NBTParser.markAllBagItems(player, false, true);
			NBTParser.markAllEntityItems(player, true);
		}, 5);
	}
	
	@EventHandler
	public void onItemAttack (EntityDamageByEntityEvent e) {
		if ( ! (e.getDamager() instanceof Player) ) return;
		Player player = (Player) e.getDamager();
		ItemStack item = NBTParser.safeMark(player.getInventory().getItemInMainHand(), null);
		if ( item != null && item != player.getInventory().getItemInMainHand() ) {
			player.getInventory().setItemInMainHand(item);
		}
	}
}
