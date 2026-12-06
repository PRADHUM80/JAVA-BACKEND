package com.revisied.ContractBetween.Rule;

import java.util.HashSet;
import java.util.Set;

public class Size1 
{
	public static void main(String[] args) {
		
		Set<String> set = new HashSet<String>();
		
		set.add("Ankit");
		set.add("Ankit");
		
		System.out.println(set.size()); // 1
		System.out.println(set);
		
		
		/**
		 * Bcz HashSet Duplicate Value Add Nhe Krta Hai,
		 * And Both Have Same HashCode So Duplicate is not allowed
		 */
	}
}
