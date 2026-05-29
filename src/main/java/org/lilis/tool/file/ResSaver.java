package org.lilis.tool.file;

import org.lilis.lilis_af_nbt.Main;

import java.io.File;

public class ResSaver {
	public static void save (String path, boolean b) {
		File f = new File(Main.i.getDataFolder(), path);
		if ( ! f.exists() || (f.exists() && f.length() == 0) ) {
			Main.i.saveResource(path, true);
			return;
		}
		if ( ! b && f.exists() ) return;
		Main.i.saveResource(path, b);
	}
}
