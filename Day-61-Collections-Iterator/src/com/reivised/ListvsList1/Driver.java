package com.reivised.ListvsList1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Driver 
{
	public static void main(String[] args) {
		
//		1st 
		List<String> list = new ArrayList<String>(); // using list--> new Keyword
		
		
		
//		2nd 
		List<String> list1 = Arrays.asList("BLR", "DL", "CH" , "OD"); // 4
		System.out.println(list1.size());
		
//		trying to modify..
		list1.add(2, "BR");
		System.out.println(list1);
				
		/**
		 * 4
Exception in thread "main" java.lang.UnsupportedOperationException
	at java.base/java.util.AbstractList.add(AbstractList.java:155)
	at com.reivised.ListvsList1.Driver.main(Driver.java:21)

		 */
	}
}
