package com.revisied.LinkedHashSet1;

import java.util.LinkedHashSet;
import java.util.Set;

public class Driver 
{
	public static void main(String[] args) {
		
		Set<String> set = new LinkedHashSet<String>();
		
		set.add("BLR");
		set.add("DL");
		set.add("GGN");
		set.add("AHM");
		set.add("HYD");
		set.add("CH");
		set.add("HYD");
		set.add("CH");
		
		System.out.println(set); //[BLR, DL, GGN, AHM, HYD, CH]

		/**
		 * Unique
		 * Oedrer Maintain
		 * tc - O(N)
		 */
	}
}
