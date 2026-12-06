package com.revisied.Capacity;

public class Main
{
	public static void main(String[] args) {
		
		int requestCapacity = 20;
		int actualCapacity = 1; // Starting From 1
		
		while(actualCapacity < requestCapacity)
		{
			actualCapacity *= 2;
		}
		
		System.out.println(actualCapacity);
	}
}
