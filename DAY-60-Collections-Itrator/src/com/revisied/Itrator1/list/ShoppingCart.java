package com.revisied.Itrator1.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class ShoppingCart {

	public static void main(String[] args) 
	{
		
		List<String> cart = new ArrayList<String>(); 
		cart.add("Laptop");
		cart.add("Mouse");
		cart.add("Keyboard");
		cart.add("Monitor");
		
		Iterator<String> itr = cart.iterator();
		
		while(itr.hasNext())
		{
			String product = itr.next();
			System.out.println(product);
			
			if(product.equals("Mouse"))
			{
				itr.remove();
			}

		}

	}

}
