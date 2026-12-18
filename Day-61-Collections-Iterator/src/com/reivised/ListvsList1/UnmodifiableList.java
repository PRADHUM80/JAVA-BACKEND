package com.reivised.ListvsList1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class UnmodifiableList 
{
	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>(); // using list--> new Keyword
		list.add("Delhi");
		list.add("Patna");
		
		
//		2nd 
		List<String> list1 = Arrays.asList("BLR", "DL", "CH" , "OD"); // 4
		System.out.println(list1.size());
		
//		trying to modify..
		list1.add(2, "BR");
		System.out.println(list1);
		
		
		List<String> unmodifiableList = Collections.unmodifiableList(list); // Rea Only
		unmodifiableList.set(0, "Something");
		
		/**
		 * 4
Exception in thread "main" java.lang.UnsupportedOperationException
	at java.base/java.util.AbstractList.add(AbstractList.java:155)
	at com.reivised.ListvsList1.UnmodifiableList.main(UnmodifiableList.java:22)
	

	
	
	
	
	Why use it?
- To protect data from accidental modification.
- To safely return a list from a method.
- To provide read-only data to another class.
- To maintain encapsulation.

		 */
	}


}
