package com.Set.Revision;

import java.util.HashSet;
// Internal Working Of HashCode And Index...
public class HashCode2 
{
	public static void main(String[] args) {
		
//		HashSet<Integer> set = new HashSet<Integer>();
//		set.add(25);
		int key = 25;
		
		/**
		 *   25
			 ↓
			hashCode()
			 ↓
			25
			 ↓
			spread hash
			 ↓
			bucket index
			 ↓
			store value
		 */
		
		int hash = Integer.hashCode(25);
		
		int spreadHash = hash ^(hash >>> 16);
		
		int index = (16 - 1) & spreadHash;
		
		System.out.println("Hash code: " + hash); // 25
        System.out.println("Spread hash: " + spreadHash); // 25
        System.out.println("Bucket index: " + index); // 9
	}
}
