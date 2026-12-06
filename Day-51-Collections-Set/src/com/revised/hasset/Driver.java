package com.revised.hasset;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) 
	{	
//		Default Capacity : 16 (indexx = 0 to 15)..
		HashSet<String> cities = new HashSet<String>();
		cities.add("BLR");
		cities.add("CH");
		cities.add("DL");
		cities.add("BR");
		cities.add("OD");
		cities.add("BLR");
		
		System.out.println(cities); //[BR, CH, OD, DL, BLR]
		/**
		 * HashSet --
		 * Unique Value Added.
		 * Not Maintain The Order.
		 * Q. Why Not Maintain The Order .. ?
		 */

	}

}
