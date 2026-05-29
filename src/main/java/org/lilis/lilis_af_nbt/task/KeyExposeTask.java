package org.lilis.lilis_af_nbt.task;

import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;
import org.lilis.lilis_af_nbt.Main;
import org.lilis.lilis_af_nbt.utils.item.NBTParser;
import org.lozin.lilislib.tool.string.Logger;
import org.lozin.lilislib.tool.string.TimeUtil;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class KeyExposeTask {
	private static final AtomicBoolean isRunning = new AtomicBoolean(false);
	public static long interval;
	public static double radius;
	private static BukkitRunnable task;
	
	public static void reload () {
		stop();
		//readConfig();
		start();
	}
	
	public static void stop () {
		if ( task != null ) {
			task.cancel();
			task = null;
		}
		isRunning.set(false);
	}
	
	public static void start () {
		if ( isRunning.get() ) {
			Logger.log(Main.i, "&c[WARNING] &f任务已在运行，无需重复启动");
			return;
		}
		readConfig();
		task = new BukkitRunnable() {
			@Override
			public void run () {
				Bukkit.getScheduler().runTaskAsynchronously(Main.i, () -> {
					Bukkit.getOnlinePlayers().forEach(player -> {
						NBTParser.markAllBagItems(player, false, false);
						NBTParser.markAllEntityItems(player, false);
					});
				});
			}
		};
		task.runTaskTimerAsynchronously(Main.i, 0, interval);
		isRunning.set(true);
	}
	
	public static void readConfig () {
		try {
			String timeStr = Main.i.getConfig().getString("interval");
			interval = (TimeUtil.getTime(timeStr, TimeUnit.SECONDS)) * 20;
			Logger.log(Main.i, "&a[INFO] &f已设置刷新间隔为: &e" + interval);
			radius = Main.i.getConfig().getDouble("radius");
		}
		catch ( Exception e ) {
			interval = 20 * 60 * 5;
			radius = 5;
			Logger.log(Main.i, "&c[ERROR] &f配置文件读取错误，已使用默认值: &e" + e.getMessage());
		}
	}
}