package com.revisied.Map1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Driver 
{

	public static void main(String[] args) 
	{
		
		Set<String> set = new HashSet<String>(); // internally --> HashMap
		set.add("tyui"); // hashMap --> key = tyui , Value ? --> Dummy Value.
		
//		Storing Key (Key will be Unique) and Value (CAN Be Duplicate)..
		Map<String, String> map = new HashMap<String, String>(); // Default Value --> 16
		
		map.put("KA", "BLR");
		map.put("TN", "CH");
		map.put("TS", "HYD");
		map.put("AP", "VPT");
		map.put("GJ", "Gandhinagar1");
		
//		Duplicate Value Allowed Here
		map.put("PB", "CH");
		map.put("HR", "CH");
		
//		Here Key is Taking Duplicate Then what will be Outpu
		map.put("GJ", "Gandhinagar2");
		
		System.out.println(map);  // Output Will Be --> HashCode --> SpreadHash--> index.
		//{PB=CH, GJ=Gandhinagar, KA=BLR, TN=CH, HR=CH, TS=HYD, AP=VPT}
		
//		After Consider Key Value is Duplicate Then Show --Output 
//		{PB=CH, GJ=Gandhinagar2, KA=BLR, TN=CH, HR=CH, TS=HYD, AP=VPT}
		
		
		System.out.println(map.get("KA"));  // BLR
		/**
		 * Map.get("KA") --> BLR --Working --> 0(1).
		 * 1. Calculate the HAshCode for the "KA".
		 * 2. BAsed on The HashCode , it Will identify the index(7th) where "KA" is Stored.
		 * 3. it Check the index and Read The Value.
		 */
		
		
		
		/**
		 * 	1. Calculates the hash of "HR".
			2. Finds the bucket index.
			3. Checks keys inside that bucket.
			4. Uses equals() to compare keys.
			5. Finds "HR" and returns "CH".
		 */
		
		

		
		/**
		 * if two object have same HashCode and equal false then both element store same Bucket
		 * When s2 is inserted:
			1. HashMap calculates the hash code.
			2. It finds the same bucket.
			3. It compares s2 with s1 using equals().
			4. equals() returns false.
			5. Therefore, s2 is stored as another node in the same bucket.
		 */
		
		/**
		 * if two object have same HashCode and equal TRUE then both element store same Bucket
		 * 	1. HashSet calculates the hash code.
			2. It finds the same bucket.
			3. It compares the objects using equals().
			4. equals() returns true.
			5. HashSet rejects the second object.
		 */
	}

}
