package org.lilis.lilis_af_nbt.commands.command_pack;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.lilis.lilis_af_nbt.utils.item.NBTParser;

public class C_Expose {
	public static boolean run (CommandSender sender, String[] args) {
		if ( ! can(args) || ! (sender instanceof Player) ) return false;
		Player p = (Player) sender;
		NBTParser.markAllBagItems(p, true, false);
		NBTParser.markAllEntityItems(p, false);
		return true;
	}
	
	private static boolean can (String[] args) {
		return args.length == 1 && args[0].equalsIgnoreCase("expose");
	}
}
