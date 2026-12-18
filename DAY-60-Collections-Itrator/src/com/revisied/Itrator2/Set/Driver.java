package com.revisied.Itrator2.Set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {
		
		Set<String> products = new HashSet<String>(); //16
		
		products.add("Iphone9");
		products.add("Iphone19");
		products.add("Iphone29");
		
//		iterator -- Iterator
		Iterator<String> itr = products.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());  //.next Using Printing The Actual  Elements.
//			output become Unordered..
		}
	}
}
