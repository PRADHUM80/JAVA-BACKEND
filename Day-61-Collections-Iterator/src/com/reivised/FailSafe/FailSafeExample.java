package com.reivised.FailSafe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FailSafeExample {

	public static void main(String[] args) {
		
		List<String> cities = new ArrayList<String>();
		
		cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Patna");
        
        Iterator<String> itr = cities.iterator();
        
        while(itr.hasNext())
        {
        		String city = itr.next();
        		System.out.println(city);
        		
        		if(city.equals("Mumbai"))
        		{
        			cities.remove(city); // Direct Modification
        			/**
        			 * New List...
        			 * Delhi
					Mumbai
        			 */
        		}
        }

        System.out.println("Final List: " + cities); // Final List: [Delhi, Patna]
	}
}
