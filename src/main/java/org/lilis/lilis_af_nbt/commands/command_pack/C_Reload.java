package org.lilis.lilis_af_nbt.commands.command_pack;

import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import org.lilis.lilis_af_nbt.Main;
import org.lilis.lilis_af_nbt.task.KeyExposeTask;
import org.lilis.lilis_af_nbt.utils.item.NBTParser;
import org.lilis.tool.file.resources.YamlResource;
import org.lozin.lilislib.tool.string.Mesa;
import org.lozin.lilislib.tool.yaml.YamlFactory;

public class C_Reload {
	public static JavaPlugin plugin = Main.getPlugin(Main.class);
	
	public static boolean run (CommandSender sender, String[] args) {
		if ( ! can(args) ) return false;
		long start = System.currentTimeMillis();
		plugin.reloadConfig();
		YamlFactory.clearCache(plugin, null);
		YamlResource.save();
		KeyExposeTask.reload();
		NBTParser.init();
		Mesa.send(sender, "&f[&bLAN&f] &7插件重载完成 &8(" + (System.currentTimeMillis() - start) + "ms)");
		return true;
	}
	
	private static boolean can (String[] args) {
		return args.length == 1 && args[0].equalsIgnoreCase("reload");
	}
}
