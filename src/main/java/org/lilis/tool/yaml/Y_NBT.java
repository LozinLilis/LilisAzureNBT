package org.lilis.tool.yaml;

import org.lilis.tool.file.resources.YamlResource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Y_NBT {
	public static Map<String, Object> keyValue = new HashMap<>();
	
	public static void flush () {
		keyValue.clear();
		for ( String key : getTopKeys() ) {
			Object value = get(key);
			keyValue.put(key, value);
		}
	}
	
	public static List<String> getTopKeys () {
		return Y.getTopKeys(YamlResource.nbt.path);
	}
	
	public static Object get (String key) {
		return Y.get(YamlResource.nbt.path, key);
	}
	
	public static String getString (String key) {
		return Y.getString(YamlResource.nbt.path, key);
	}
}
