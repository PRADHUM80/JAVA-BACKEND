package com.reivised.FailSafe;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Product {

	public static void main(String[] args) {
		
		List<String> products = new CopyOnWriteArrayList<>();
		
			products.add("Laptop");
	        products.add("Mouse");
	        products.add("Keyboard");
	        products.add("Charger");
	        products.add("Monitor");
	        
	        Iterator<String> itr = products.iterator();
	        
	        while(itr.hasNext())
	        {
	        		String product = itr.next();
	        		System.out.println(product);
//	        		Old-SnapShots..
	        		//Laptop ,Mouse, Keyboard, Charger, Monitor
	        		
	        		if(product.equals("Mouse") || product.equals("Charger"))
	        		{
	        			products.remove(product);
	        		}
	        }
//	        new SnapShots..
	        System.out.println(products); // [Laptop, Keyboard, Monitor]
	}
}
