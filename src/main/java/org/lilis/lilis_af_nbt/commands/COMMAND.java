package org.lilis.lilis_af_nbt.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.lilis.lilis_af_nbt.Main;
import org.lilis.lilis_af_nbt.commands.command_pack.C_Expose;
import org.lilis.lilis_af_nbt.commands.command_pack.C_Reload;
import org.lozin.lilislib.tool.string.Mesa;

public class COMMAND implements CommandExecutor {
	@Override
	public boolean onCommand (CommandSender s, Command c, String l, String[] a) {
		if ( c.getName().equals(Main.RC.lilis_af_nbt.name()) && s.isOp() ) {
			if ( C_Expose.run(s, a) ) return true;
			if ( C_Reload.run(s, a) ) return true;
			sendHelp(s);
		}
		return false;
	}
	
	public void sendHelp (CommandSender s) {
		Mesa.send(s, " ",
		          "&8&m          &r &e&lLilis &6&lANL &8&m          &r",
		          " ",
		          "&f命令集:",
		          "&8-  &f/lan",
		          "&8-  -  &7expose  &8强制更新背包物品和周围的物品",
		          "&8-  -  &7reload  &8重载插件",
		          " ",
		          "&8&m          &r &e&lLilis &6&lANL &8&m          &r",
		          " "
		);
	}
}
