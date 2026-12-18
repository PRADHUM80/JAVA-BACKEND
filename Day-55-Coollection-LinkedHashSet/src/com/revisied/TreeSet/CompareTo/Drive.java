package com.revisied.TreeSet.CompareTo;

import java.util.Set;
import java.util.TreeSet;

public class Drive {

	public static void main(String[] args) {
		
		Set<String> set = new TreeSet<String>();
		
		set.add("BLR");
		set.add("BLR");
		set.add("DL");
		
		System.out.println(set); // [BLR, DL]

	}

}
