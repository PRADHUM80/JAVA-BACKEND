package com.reivised.ConcurrentHashMap;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Main 
{
	public static void main(String[] args) 
	{
		ConcurrentHashMap<Integer, String> std  = new ConcurrentHashMap<Integer, String>();
		std.put(101, "Pradhum");
		std.put(102, "Rahul");
		std.put(103, "Sahwaj");
		std.put(104, "Ankit");
		
		Iterator<Map.Entry<Integer, String>> itr = std.entrySet().iterator();
		
//	     Map modification after iterator creation
        std.put(104, "Anu");
        
        while(itr.hasNext())
        {
        		Map.Entry<Integer, String> entry = itr.next();
        		
        		System.out.println(entry.getKey() + " = " + entry.getValue());
        		
        }
        
        System.out.println("Student: " + std);
	}
	
	/**
	 * | CopyOnWriteArrayList` | 			`ConcurrentHashMap` |

		| Uses snapshot | 							 Does not use a fixed snapshot |
		| Iterator sees old data | 					 Iterator may see new data |
		| Best for many reads, few writes |  		 Best for concurrent reads and writes |
		| Stores list elements | 					 Stores key-value pairs |
		| Iterator does not support remove |			 Iterator supports safe removal |
		
		
		
		Internally Working:  
		
			Iterator created
			       ↓
			Map is modified
			       ↓
			Iterator continues safely
			       ↓
			It may or may not show the new entry
	 */
}
