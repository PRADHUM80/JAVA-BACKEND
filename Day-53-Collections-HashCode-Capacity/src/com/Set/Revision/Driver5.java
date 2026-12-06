package com.Set.Revision;

public class Driver5 {

	public static void main(String[] args) {
		String s1 = "FB";
		String s2 = "Ea";
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s1.equals(s2));
		

		/**
		 * If two objects have same hashCode, they may or may not be equal
			HashCode same hai: 2236
			Equals false hai.
			Dono different Strings hain.
			 is called  Hash Collision kehte hain.

		 */

	}

}
