package com.revisied.FindIndex;

import java.util.HashSet;

public class Index {

	public static void main(String[] args) 
	{
		String element = "PRADHUM";
		int hash = element.hashCode();
		System.out.println(hash); // 395567387
		
//		bitwise AND Operator hash & (N  - 1) --> hashCode & 15 --> 0 to 15 --->
		int spreadHash = hash ^ (hash >>> 16); // hash = 395567387
		
//		Why do we use spreadHash?
//      Java HashMap (which HashSet uses internally) spreads the hash bits to help 
//		distribute elements across buckets more effectively.
		
		int index = spreadHash & 15;
		System.out.println(index);  // 8
		
//		Default Capacity : 16 (indexx = 0 to 15)..
		HashSet<String> cities = new HashSet<String>();
		cities.add("BLR");
		cities.add("CH");
		cities.add("DL");
		cities.add("BR");
		cities.add("OD");
		cities.add("BLR");
		
		System.out.println(cities);
		
		


	}

}
