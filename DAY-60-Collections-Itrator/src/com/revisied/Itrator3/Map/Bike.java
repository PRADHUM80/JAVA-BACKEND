package com.revisied.Itrator3.Map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class Bike {
	public static void main(String[] args) {
		
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		
		map.put("Hero", 90000);
		map.put("Bullet", 210000);
		map.put("Apache", 150000);
		map.put("Scoty", 200000);
		
//		Convert into EntrySet
		Set<Entry<String, Integer>> bike = map.entrySet();
		
//		Iterator
		Iterator<Entry<String, Integer>> itr = bike.iterator();
		
		while(itr.hasNext())
		{
			 Entry<String, Integer> price = itr.next();
			 System.out.println(price);
		}
	}
}
