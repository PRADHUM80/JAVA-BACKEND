package com.revisied.CopyOnWrite;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Driver 
{
	public static void main(String[] args) 
	{
		CopyOnWriteArrayList<String> cities = new CopyOnWriteArrayList<String>();
		
		cities.add("BR");
		cities.add("CH");
		cities.add("DL");
		cities.add("KA");
		cities.add("MH");
		
//		Iterator.. --> Modify Without Showing Error.. By Using COpyOnWrite Array.
//		Internally --> SnapShot --	
//      Iterator creates a snapshot here
		Iterator<String> itr = cities.iterator();
//		   This is added to the current list,
//         but not to itr's old snapshot
		cities.add("OD");
		cities.add("PB");
		
	    System.out.println("Current List: " + cities);
	    
	    System.out.println("SnapShots :  Data:");

	    while (itr.hasNext()) 
	    {
            String city = itr.next();
            System.out.println(city);
        }
		
	}
}
