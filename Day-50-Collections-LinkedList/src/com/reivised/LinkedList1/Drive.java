package com.reivised.LinkedList1;

import java.util.LinkedList;

public class Drive {

	public static void main(String[] args) 
	{
//		Creating LinkedList Which Can Store An Elements..
		
		LinkedList<String> list = new LinkedList<String>();
		
//		Storing Elements.
		list.add("BLR");
		list.add("CH");
		list.add("HYD");
		list.add("MYSORE");
		list.add("DL");
		list.add("CG");
		list.add("AHM");
		
//		Duplicate allowed in LinkedList
		list.add("AHM");
		
//		Read
		System.out.println(list);

	}

}
