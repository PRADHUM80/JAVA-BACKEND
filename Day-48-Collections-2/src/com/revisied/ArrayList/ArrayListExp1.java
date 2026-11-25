package com.revisied.ArrayList;

import java.util.ArrayList;
/** Interview Question
 * Q--> Once Current Capacpity full we add 10 elements . if u are adding 11th elemnets aarayList will
 * go through re-Sizing and capacity  will be incresed by 50%. in this case new capcity will be 15.
 * 
 * Initially, the ArrayList has a capacity of 10 (after its first insertion).
   Once the current capacity is full, if we try to add the 11th element, the ArrayList performs resizing.
   During resizing, the capacity increases by 50%.
   In this case, the new capacity will be: 15 Elements.
 * 
 * 
 */


public class ArrayListExp1 {

	public static void main(String[] args) 
	{
//		Default capcity : 10
		ArrayList<String> list = new ArrayList<String>(); // This will grow dynamically --> (50) inSide Parameter PAssing..
		
//		Add
		list.add("Ara");
		list.add("Chapara");
		list.add("Baliyan");
		list.add("Motihari");
		list.add("Nawada");
		list.add("BhagalPur");
		list.add("Samstipur");
		list.add("SitaMArhi");
		list.add("PAtna");
		list.add("GAya");
		
		list.add("Banaglore");
		list.add("BTM");
		
		list.add("KolKata");
		
//		Read.
		System.out.println(list);

	}

}
