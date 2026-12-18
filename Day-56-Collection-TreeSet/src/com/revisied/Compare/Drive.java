package com.revisied.Compare;

import java.util.Set;
import java.util.TreeSet;

public class Drive 
{
	public static void main(String[] args) {
		
		Set<String> set = new TreeSet<String>();
		
		set.add("BLR");
		set.add("DL");
		set.add("BR");
		set.add("OD");
		set.add("Mumbai");
		set.add("HR");
		set.add("BR");
		
		System.out.println(set); // [BLR, BR, DL, HR, Mumbai, OD]
		
		System.out.println("BR" .compareTo("DL")); //-2

		System.out.println("BLR" .compareTo("BR")); //-6
		
		System.out.println("HR" .compareTo("BR")); // 6
		
		System.out.println("BR" .compareTo("BR")); // 0
	}
}
