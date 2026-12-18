package com.revisied.CustomObject;

import java.util.Set;
import java.util.TreeSet;

public class ProductMain 
{
	public static void main(String[] args) 
	{
		Product p1 = new Product("Iphone18", "Electronic");
		Product p2 = new Product("Iphone18", "Electronic");
		Product p3 = new Product("Iphone18", "Electronic");
		Product p4 = new Product("Samsung s23", "Electronic");
		Product p5 = new Product("Lg23", "Electronic");
		
		
		Set<Product> set = new TreeSet<Product>(); // Treeset comparewill be Object.
		set.add(p1);
		set.add(p2);
		set.add(p3);
		set.add(p4);
		set.add(p5);
		
		System.out.println(set);
	}
}
