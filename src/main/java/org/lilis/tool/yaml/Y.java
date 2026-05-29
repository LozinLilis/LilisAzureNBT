package org.lilis.tool.yaml;

import org.bukkit.plugin.java.JavaPlugin;
import org.lilis.lilis_af_nbt.Main;
import org.lozin.lilislib.tool.yaml.YamlService;

import java.util.List;

public class Y {
	private static final JavaPlugin plugin = Main.getPlugin(Main.class);
	
	public static Object get (String relative, String key) {
		return YamlService.get(plugin, relative, key);
	}
	
	public static String getString (String relative, String key) {
		return YamlService.getString(plugin, relative, key);
	}
	
	public static List<String> getTopKeys (String relative) {
		return YamlService.getTopKeys(plugin, relative);
	}
	
	public static void set (String relative, String key, Object value) {
		YamlService.set(plugin, relative, key, value);
	}
}
