package com.revisied.Map1;

import java.util.HashMap;
import java.util.Map;

public class Main1 {

	public static void main(String[] args) {
		
		Map<String, Integer> map = new HashMap<String, Integer>();
		map.put(null, 10);
		map.put(null, 20);
		map.put("A", null);
		map.put("B", null);
		
		System.out.println(map.size()); // 3
		System.out.println(map.get(null)); // Override A So Print B yani 20.

	}

}
