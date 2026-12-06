package com.revised.index1;

import java.util.HashSet;
import java.util.Set;

public class Main {

	public static void main(String[] args) 
	{
		int arr[] = {10, 20 , 30, 40, 50};
		
//		Default Capacity 16..
		Set<Integer> s = new HashSet<Integer>();
		
//		Adding Elements...
		for(int key : arr)
		{
			s.add(key);
		}
		
		System.out.println("HashSet : " + s);
		
//		MAnaula Calculate To UnderStand Bucket Index..
		
		int capacity = 16;
		for(int key : arr)
		{
			int hash = Integer.hashCode(key);
//			formula Find index
			int spreadHash = hash ^(hash >>> 16);
			
			int index = spreadHash & (capacity - 1); //Formula
			
			System.out.println("Key = " + key + " " + "Hash = " + hash + " " + "index = " + index );
		}

	}

	/**
	 * Step1 : First find HashCode if Elements was String Then convert integer Value.
	 * Step2 : SpreadHash Use = hash ^(hash >>> 16);
	 * Step3 : index value = spreadHash & (capacity - 1);
	 * Step4 : LoadFactor = 0.75 (default)
	 * Step5 : Threslod Value = LoadFactor * Capacity(ActualCapacity)..
	**/
}