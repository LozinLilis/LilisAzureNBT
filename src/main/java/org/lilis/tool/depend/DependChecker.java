package org.lilis.tool.depend;

import org.bukkit.Bukkit;
import org.lilis.lilis_af_nbt.Main;
import org.lozin.lilislib.tool.string.Logger;

public class DependChecker {
	public static boolean shouldDisable = false;
	
	public static void shouldDisable () {
		if ( shouldDisable ) {
			Logger.log(Main.getPlugin(Main.class), "&c依赖缺失，已停用本插件");
			Bukkit.getPluginManager().disablePlugin(Main.getPlugin(Main.class));
		}
	}
	
	public enum Depends {
		AzureFlow,
		LilisLib;
		
		public static void checkAll () {
			int count = Depends.values().length;
			Logger.log(Main.getPlugin(Main.class), "&7正在检查 &9" + count + " &7个依赖");
			for ( Depends depend : values() ) {
				if ( depend.exist() ) {
					count--;
					Logger.log(Main.getPlugin(Main.class), "&7已找到依赖 &e" + depend.name());
				}
				else {
					Logger.log(Main.getPlugin(Main.class), "&c未找到依赖 &e" + depend.name());
				}
			}
			if ( count == 0 ) {
				Logger.log(Main.getPlugin(Main.class), "&a依赖检查完成");
			}
			else {
				Logger.log(Main.getPlugin(Main.class), "&c依赖缺失 &e" + count + "&c 个");
				shouldDisable = true;
			}
		}
		
		public boolean exist () {
			return Bukkit.getPluginManager().getPlugin(name()) != null;
		}
	}
}
