package com.revisied.AraayList.add;

import java.util.ArrayList;

public class Driver {

	public static void main(String[] args)
	{
		ArrayList<String> cities = new ArrayList<String>();
		
		cities.add("Bangalore");
		cities.add("Mysore");
		cities.add("Hyd");
		cities.add("CH");
		cities.add("AHM");
		cities.add("Mumbai");
		
//		System.out.println(cities);
		
		
		cities.remove(0);
		cities.add(0, "Bihar");
		System.out.println(cities);

	}

}
