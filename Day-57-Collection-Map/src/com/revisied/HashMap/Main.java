package com.revisied.HashMap;

import java.util.HashMap;

public class Main 
{
	public static void main(String[] args) 
	{
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		
		map.put(101, "Rahul");
		map.put(102, "Raju");
		map.put(103, "Amit");
		map.put(104, "Manshi");
		map.put(105, "Anu");
		
		System.out.println(map); //{101=Rahul, 102=Raju, 103=Amit, 104=Manshi, 105=Anu}
		
		System.out.println(map.get(103)); // Amit
		
		System.out.println(map.remove(102));  // Raju
		
		
	}
}
