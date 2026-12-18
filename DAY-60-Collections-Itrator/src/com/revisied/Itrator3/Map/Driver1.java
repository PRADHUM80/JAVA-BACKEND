package com.revisied.Itrator3.Map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class Driver1 {
	public static void main(String[] args) {
		
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		map.put("Iphone17", 91000);
		map.put("Iphone16", 81000);
		map.put("Iphone15", 71000);
		map.put("Iphone14", 61000);
		
//		convert Map into EntrySet.
		Set<Entry<String, Integer>> set = map.entrySet();
		
//		Iterator
		Iterator<Entry<String, Integer>> itr = set.iterator();
		
		while(itr.hasNext())
		{
			Entry<String, Integer> products = itr.next();
			
			System.out.println(products + products.getKey() + " : " + products.getValue());
		}
		
	}
}
