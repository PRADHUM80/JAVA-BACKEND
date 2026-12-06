package com.Set.Revision;

import java.util.HashSet;

public class HashSet2 
{
	public static void main(String[] args) 
	{
		int number[] = {10, 20, 10, 30, 20, 40, 50, 30};
		
		HashSet<Integer> uniqueNumber = new HashSet<Integer>();
		
		for(int num : number)
		{
			uniqueNumber.add(num);
		}
		
		System.out.println("Unique Number : " + uniqueNumber); // Unique Number : [50, 20, 40, 10, 30]
		
		System.out.println(uniqueNumber.size()); // 5
		
		System.out.println(uniqueNumber.contains(40)); // true
		
		System.out.println(uniqueNumber.remove(50)); // true
		System.out.println(uniqueNumber); // [20, 40, 10, 30]
		
		System.out.println(uniqueNumber.add(50)); // true
		System.out.println(uniqueNumber); // [50, 20, 40, 10, 30]
	}
}
