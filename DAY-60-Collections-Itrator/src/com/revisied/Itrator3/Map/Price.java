package com.revisied.Itrator3.Map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class Price {
	public static void main(String[] args) {
		
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		map.put(100000, 18);
		map.put(200000, 28);
		map.put(300000, 38);
		map.put(400000, 48);
		map.put(500000, 58);
		
//		Convert into Into EntrySet
		
		Set<Entry<Integer, Integer>> set = map.entrySet();
		
//		Itrator
		Iterator<Entry<Integer, Integer>> itr = set.iterator();
		
		while(itr.hasNext())
		{
			Entry<Integer, Integer> gst = itr.next();
			System.out.println(gst);
		}
	}
}
