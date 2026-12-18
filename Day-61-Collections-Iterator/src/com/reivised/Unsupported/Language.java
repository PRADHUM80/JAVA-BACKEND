package com.reivised.Unsupported;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class Language {

	public static void main(String[] args) {
		
		List<String> list = Arrays.asList("Java", "Python", "C++");

		ListIterator<String> iterator = list.listIterator();

		while (iterator.hasNext()) {
		    String value = iterator.next();

		    if (value.equals("C++")) {
		        iterator.set("C#");   // Works
		        
		        iterator.add("SQL");     // UnsupportedOperationException
		        iterator.remove();       // UnsupportedOperationException
		        /**
		         * so using Also, List.of() does not support set(), add(), or remove():
		         */
		    }
		}
//		List<String> list = new ArrayList<>(Arrays.asList("Java", "Python", "C++"));
//		
//		ListIterator<String> itr = list.listIterator();
//		
//		while(itr.hasNext())
//		{
//			String value = itr.next();
//			
//			if (value.equals("C++")) {
//                itr.set("C#");
//                itr.add("SQL");
//            }
//				
//		}
//		
		System.out.println(list);
	}
}
