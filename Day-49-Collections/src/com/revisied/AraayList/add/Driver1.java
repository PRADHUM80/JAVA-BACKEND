package com.revisied.AraayList.add;

import java.util.ArrayList;

public class Driver1 {

	public static void main(String[] args) 
	{
		ArrayList<String> cities = new ArrayList<String>();
		cities.add("Bangalore");
		cities.add("BTM");
		cities.add("Delhi");
		cities.add("Odisha");
		cities.add("Mumbai");
		cities.add("Kolkata");
		
		cities.remove(0);
		cities.add(0, "Bihar");
		
		System.out.println(cities);

	}

}
