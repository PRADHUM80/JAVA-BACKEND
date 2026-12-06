package com.reivised.LinkedList1;

import java.util.LinkedList;

public class AddingElements {

	public static void main(String[] args) 
	{
		LinkedList<String> cities = new LinkedList<String>();
		
		cities.add("ARA");
		cities.add("PATNA");
		cities.add("Chapara");
		cities.add("Siwan");
		cities.add("GAYA");
		System.out.println("Before Adding Cities ---> " + cities);
		
		cities.add(3, "Dist of BIHAR");
		System.out.println("After Adding --> " + cities);

	}

}
