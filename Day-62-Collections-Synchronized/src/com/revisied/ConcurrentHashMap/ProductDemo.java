package com.revisied.ConcurrentHashMap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ProductDemo {

	public static void main(String[] args) {
		
		ConcurrentHashMap<String, Integer> products = new ConcurrentHashMap<String, Integer>();
		
//		Map<String, Integer> products = Collections.synchronizedMap(new HashMap<>())
		
		  products.put("Iphone", 180000);
	      products.put("Sumsung", 120000);
	      
//	       Customer thread: Read price
	      Thread customer = new Thread(()-> {
	    	   System.out.println("Customer reading price: " + products.get("Iphone"));
	      });
	      
//	      Reseller thread: Update price
	      Thread reseller = new Thread(()->{
	    	  System.out.println("Reseller updated price to 120000 " + products.put("Iphone", 200000)); 
	      });
	      
	      customer.start();
	      reseller.start();
	}
}
