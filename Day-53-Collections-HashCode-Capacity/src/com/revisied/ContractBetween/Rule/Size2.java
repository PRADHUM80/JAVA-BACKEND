package com.revisied.ContractBetween.Rule;

import java.util.HashSet;
import java.util.Set;

public class Size2 
{
	public static void main(String[] args) {
		
		Set<StudentSize> set = new HashSet<StudentSize>();
		
		StudentSize std1 = new StudentSize("ANKIT", 10);
		StudentSize std2 = new StudentSize("ANKIT", 10);
		
		set.add(std1);
		set.add(std2);
		
		System.out.println(set.size()); // 2
		
		/**
		 * Without equals() and hashCode() → size 2
		   With equals() and hashCode()    → size 1
		 */
	}
}
