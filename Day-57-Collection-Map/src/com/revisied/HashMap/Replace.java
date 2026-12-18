package com.revisied.HashMap;

import java.util.HashMap;
import java.util.Map;

public class Replace 
{
	public static void main(String[] args) {
		
		Map<String, Integer> map = new HashMap<String, Integer>();
		
		//Key --> Same Or Value ---> Different
//		map.put(new String("A"), 10);
//		map.put(new String("A"), 20);
//		System.out.println(map.size()); // Size 1
//		System.out.println(map.get("A")); // Valaue - 20
		
		
//		Key --> Same & Value --> Same1.
//		map.put(new String("GJ"), 02);
//		map.put(new String("GJ"), 02);
//		System.out.println(map.size()); // Size 1
		
//		Key --> Same Or Value --> Different.
		map.put(new String("GJ"), 02);
		map.put(new String("GJ"), 06);
		System.out.println(map.size()); // Size 1
		
	}
}
