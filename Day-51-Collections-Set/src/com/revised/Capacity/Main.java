package com.revised.Capacity;

// Find Capacity..

public class Main {

	public static void main(String[] args)
	{
		int requestCapacity = 10;
		int actualCapacity = 1 ; // Default  1 ya Starting From 1
		
//		check Condition
		while(actualCapacity < requestCapacity)
		{
			actualCapacity *= 2;
		}
		
		System.out.println(actualCapacity);

	}

}
