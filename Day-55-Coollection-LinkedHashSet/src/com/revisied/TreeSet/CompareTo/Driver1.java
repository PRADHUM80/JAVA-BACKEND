package com.revisied.TreeSet.CompareTo;

import java.util.Set;
import java.util.TreeSet;

public class Driver1 {

	public static void main(String[] args) {
		
		Set<Integer> set = new TreeSet<Integer>();
		
		set.add(20);
		set.add(10);
		set.add(30);
		set.add(40);
		set.add(20);
		set.add(50);
		set.add(60);
		set.add(400);
		
		System.out.println(set);
	}
}
