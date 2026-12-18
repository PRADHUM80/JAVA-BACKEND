package ccom.reivised.FailFast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FailFastExample {

	public static void main(String[] args) {
		
		List<String> cities = new ArrayList<String>();
		cities.add("Delhi");
        cities.add("Bangalore");
        cities.add("Mumbai");
        cities.add("Patna");

//        Itrator.
        Iterator<String> itr = cities.iterator();// Here Arraylist ModificationCount and Save Karta hai
//        Internally -->  expectedModCount = list.modCount;
        while(itr.hasNext())
        {
        		String city = itr.next();
        		
//       Throw -> ConcurrentModificationException 		
//        		if(city.equals("Mumbai"))
//        		{
//        			cities.remove(city); // Wrong hai
//        		}
        		
//        		System.out.println(city);
        		
        		
        		
        		
        		
        		
//        		But Here Not Showing ConcurrentModificationException.
        		if(city.equals("Mumbai"))
        		{
//        			using itrator refrence == itr
        			itr.remove();
        		}
        		
        }
        
        System.out.println(cities); // [Delhi, Bangalore, Patna]
        
        
	}
}
