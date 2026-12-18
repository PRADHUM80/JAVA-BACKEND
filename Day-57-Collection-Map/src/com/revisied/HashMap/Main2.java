package com.revisied.HashMap;

import java.util.HashMap;

public class Main2 {

	public static void main(String[] args) 
	{
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		
		map.put(101, "Java");
		map.put(102, "SQL");
		map.put(103, "Python");
		map.put(104, "SpringBoot");
		
		System.out.println(map.containsKey(102)); // true
		
		System.out.println(map.containsValue("Java")); // true
		
		System.out.println(map.keySet()); // [101, 102, 103, 104]
		
		System.out.println(map.values()); // [Java, SQL, Python, SpringBoot]

	}

}
