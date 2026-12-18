package com.revisied.CollectionsSyncronized;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Main {

	public static void main(String[] args) {
		
		Map<String, Integer> map = Collections.synchronizedMap(new HashMap<>());
		
		map.put("Iphone18", 180000);
		map.put("Samsung s26", 160000);
		map.put("Nokia", 12000);
		
		System.out.println(map);
		
		map.put("Nokia", 300000);
		System.out.println(map);
	}
}
