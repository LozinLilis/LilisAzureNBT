package org.lilis.lilis_af_nbt.utils;

import org.lilis.tool.yaml.Y_NBT;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class KeyReader {
	public static List<Map.Entry<String, String>> get () {
		List<Map.Entry<String, String>> list = new ArrayList<>();
		List<String> keys = Y_NBT.getTopKeys();
		for ( String key : keys ) {
			list.add(new AbstractMap.SimpleEntry<>(key, Y_NBT.getString(key)));
		}
		return list;
	}
}
