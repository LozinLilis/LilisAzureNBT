package org.lilis.lilis_af_nbt.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.lilis.lilis_af_nbt.Main;
import org.lilis.lilis_af_nbt.commands.tab_pack.T_Top;

import java.util.Collections;

public class TAB implements TabCompleter {
	@Override
	public java.util.List<String> onTabComplete (CommandSender s, Command c, String l, String[] a) {
		if ( c.getName().equals(Main.RC.lilis_af_nbt.name()) ) {
			if ( T_Top.can(a) ) return T_Top.get(a);
		}
		return Collections.emptyList();
	}
}
