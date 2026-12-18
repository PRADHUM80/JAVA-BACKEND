package com.revisied.Itrator1.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver 
{
	public static void main(String[] args) {
		
		List<String> products = new ArrayList<String>();
		products.add("IPhone19");
		products.add("IPhone18");
		products.add("IPhone17");
		products.add("IPhone16");
		products.add("IPhone15");
		products.add("IPhone14");
		
//		using for Loop
		System.out.println("For Loop Start:");
		for(int index = 0; index < products.size() ; index++)
		{
			System.out.println(products.get(index));
			
		}
		System.out.println("For Loop End:");
		
//		for Each Loop
		System.out.println("For Each Start:");
		for(String product : products)
		{
			System.out.println(product);
		
		}
		System.out.println("For Each End:");
		
		
//		Using Iterator
		System.out.println("using Iterator");
		Iterator<String> itr = products.iterator();
		while(itr.hasNext()) // Checks if next Elements is avilable or not ---> Forward Direction..
		{
			String product = itr.next(); // getting the Elements
			System.out.println(product);
		}
	}
}
