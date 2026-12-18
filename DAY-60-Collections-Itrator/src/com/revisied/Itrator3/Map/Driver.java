package com.revisied.Itrator3.Map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Driver 
{
	public static void main(String[] args) {
		
		Map<String, String> map = new HashMap<String, String>();
		
		map.put("KA", "BLR");
		map.put("BR", "PAT");
		map.put("OD", "BBSR");
		
//		convert the map to set of Entries(Map --> Set --> apply Iterator)
		Set<Entry<String, String>> set = map.entrySet(); // using entrySet means --> Store The Elements 
		
//		Iterator..
		Iterator<Entry<String, String>> itr = set.iterator();
		
		while(itr.hasNext())
		{
			Entry<String, String> entry = itr.next();
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
	}
}
