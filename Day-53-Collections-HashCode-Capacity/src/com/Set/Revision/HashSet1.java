package com.Set.Revision;

import java.util.HashSet;

public class HashSet1 {

	public static void main(String[] args) 
	{
		HashSet<String> mobileNumber = new HashSet<String>();
		mobileNumber.add("8084267802");
		mobileNumber.add("234567890");
		mobileNumber.add("0987654321");
		mobileNumber.add("8084267802"); // Duplicate not allow...
		mobileNumber.add(null);
		mobileNumber.add(null); // Single Null Value Read...
		
		System.out.println(mobileNumber); // [0987654321, 8084267802, 234567890]
//		Output Order is not maintain.
		
		/**
		 * Unique Elements Can Be Store.
		 * Why Print Output is Unorder ...?
		 * Ans --  because it stores elements based on their computed-- hash codes ----rather than the sequence in which they were added.
		 */

	}

}
