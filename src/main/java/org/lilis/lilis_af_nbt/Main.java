package org.lilis.lilis_af_nbt;

import org.bukkit.plugin.java.JavaPlugin;
import org.lilis.lilis_af_nbt.commands.COMMAND;
import org.lilis.lilis_af_nbt.commands.TAB;
import org.lilis.lilis_af_nbt.event.UpdateListener;
import org.lilis.lilis_af_nbt.task.KeyExposeTask;
import org.lilis.lilis_af_nbt.utils.item.NBTParser;
import org.lilis.tool.depend.DependChecker;
import org.lilis.tool.file.resources.YamlResource;
import org.lozin.lilislib.tool.string.Logger;

import java.util.Objects;

public final class Main extends JavaPlugin {
	public static Main i;
	
	public static boolean isDebug () {
		Object debug = Main.i.getConfig().get("debug");
		try {
			return debug != null && Boolean.parseBoolean(debug.toString());
		}
		catch ( Exception e ) {
			Logger.log(Main.i, "&c[ERROR] &f配置文件的 debug 参数读取错误, 已使用默认值: &e" + e.getMessage());
			return false;
		}
	}
	
	@Override
	public void onLoad () {
		DependChecker.Depends.checkAll();
	}
	
	@Override
	public void onEnable () {
		DependChecker.shouldDisable();
		i = this;
		sendWelcomeMessage();
		registerCommands();
		YamlResource.save();
		NBTParser.init();
		KeyExposeTask.start();
	}
	
	private void sendWelcomeMessage () {
		Logger.log(this, "\n\n\n" +
				                 "\t&6" + "██╗     ██╗██╗     ██╗███████╗     █████╗ ███╗   ██╗██╗     \n" +
				                 "\t&e" + "██║     ██║██║     ██║██╔════╝    ██╔══██╗████╗  ██║██║     \n" +
				                 "\t&f" + "██║     ██║██║     ██║███████╗    ███████║██╔██╗ ██║██║     \n" +
				                 "\t&f" + "██║     ██║██║     ██║╚════██║    ██╔══██║██║╚██╗██║██║     \n" +
				                 "\t&e" + "███████╗██║███████╗██║███████║    ██║  ██║██║ ╚████║███████╗\n" +
				                 "\t&6" + "╚══════╝╚═╝╚══════╝╚═╝╚══════╝    ╚═╝  ╚═╝╚═╝  ╚═══╝╚══════╝\n" +
				                 "\n");
		Logger.log(this, "&f欢迎使用 &eLilis-AzureNBT-Lite &7" + getDescription().getVersion(),
		           "&f作者: &eLozinLilis",
		           "&fQQ: &e3531557655",
		           " "
		);
	}
	
	private static void registerCommands () {
		Objects.requireNonNull(i.getCommand(RC.lilis_af_nbt.name())).setExecutor(new COMMAND());
		Objects.requireNonNull(i.getCommand(RC.lilis_af_nbt.name())).setTabCompleter(new TAB());
		i.getServer().getPluginManager().registerEvents(new UpdateListener(), i);
	}
	
	@Override
	public void onDisable () {
		KeyExposeTask.stop();
	}
	
	public static enum RC {
		lilis_af_nbt,
	}
}
