package com.revisied.TreeSet1;

import java.util.Set;
import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) 
	{
		Set<String> set = new TreeSet<String>(); // 16
		
		set.add("BLR");
		set.add("DL");
		set.add("GGN");
		set.add("AHM");
		set.add("HYD");
		set.add("CH");
		
		System.out.println(set); // [AHM, BLR, CH, DL, GGN, HYD]
		
		/**
		 * CompareTo Methods ---> int
		 * Zero --> Same
		 * -Ve --> First One is Smaller
		 * +Ve --> First One is Large
		 * T(C) --> O(log N)..
		 */

	}

}
