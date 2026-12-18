package com.revisied.HashMap;

import java.util.HashMap;

public class Employee {

	public static void main(String[] args) 
	{
		
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		
		map.put(101, "Rahul");
		map.put(102, "Raju");
		map.put(103, "Amit");
		map.put(104, "Manshi");
		map.put(105, "Anu");

		System.out.println(map.size());  // 5
		
		System.out.println(map.isEmpty()); // false
	}

}
