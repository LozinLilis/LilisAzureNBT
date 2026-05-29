package org.lilis.tool.file.resources;

import org.lilis.tool.file.ResSaver;

public enum YamlResource {
	config("config.yml", false),
	nbt("nbt.yml", false),
	;
	public final String path;
	public final boolean replace;
	
	YamlResource (String path, boolean replace) {
		this.path = path;
		this.replace = replace;
	}
	
	public static void save () {
		for ( YamlResource r : YamlResource.values() ) {
			ResSaver.save(r.path, r.replace);
		}
	}
}
