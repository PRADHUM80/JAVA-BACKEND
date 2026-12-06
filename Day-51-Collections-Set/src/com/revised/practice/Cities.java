package com.revised.practice;

import java.util.HashSet;

import java.util.Set;

public class Cities {

	public static void main(String[] args) 
	{
		 HashSet<String> cities = new HashSet<>();

	        // Add city names
	        cities.add("Delhi");
	        cities.add("Mumbai");
	        cities.add("Kolkata");
	        cities.add("Chennai");
	        cities.add("Pune");
	        cities.add("Bengaluru");

	        System.out.println("Original cities: " + cities);

	        // Remove Delhi
	        cities.remove("Delhi");

	        System.out.println("After removing Delhi: " + cities);

	}

	/**
	 * add() → O(1) average
			remove() → O(1) average
			Overall → O(1) because the number of operations is fixed
			Space complexity → O(n)
	 */
}
