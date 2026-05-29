package org.lilis.lilis_af_nbt.commands.tab_pack;

import org.lozin.lilislib.tool.string.TabUtil;

import java.util.ArrayList;
import java.util.List;

public class T_Top {
	public static boolean can (String[] args) {
		return args.length == 1;
	}
	
	public static List<String> get (String[] args) {
		List<String> list = new ArrayList<>();
		list.add("expose");
		list.add("reload");
		return TabUtil.getCompleted(args[0], list);
	}
}
