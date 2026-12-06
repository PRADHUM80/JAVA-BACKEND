package com.forcliy.HashColission;

import java.util.HashSet;

import com.contracts.between.Equal.HashCode.Customer;

public class CustomerMain 
{
	public static void main(String[] args) 
	{
		Customer c1 = new Customer("Pradhum", "Kumar", "Pradhum443@gmail.com");
		Customer c2 = new Customer("Ankit", "Kumar", "Ak123@gmail.com");
		Customer c3 = new Customer("Sahwaj", "Ansari", "Sk123@gmail.com");
		Customer c4 = new Customer("Pradhum", "Kumar", "Pradhum443@gmail.com");
		Customer c5 = new Customer("Pradhum", "Kumar", "Pradhum443@gmail.com");
		Customer c6 = new Customer("Ankit", "Kumar", "Ak123@gmail.com");
		Customer c7 = new Customer("Sahwaj", "Ansari", "Sk123@gmail.com");
		Customer c8 = new Customer("Pradhum", "Kumar", "Pradhum443@gmail.com");
		Customer c9 = new Customer("Pradhum", "Kumar", "Pradhum443@gmail.com");
		
//		hashSet index more than 8 Elements at the Same Index..
//		Hashset Collision Default Capacity 64.
		HashSet<Customer> customer = new HashSet<Customer>(64); // Minimum Capacity = 64. then colisionStart
		
		customer.add(c1);
		customer.add(c2);
		customer.add(c3);
		customer.add(c4);
		customer.add(c5);
		customer.add(c6);
		customer.add(c7);
		customer.add(c8);
		customer.add(c9);
		
		System.out.println(customer.size());
		
		
		/**
		 * Same data + same hashCode  = duplicate
			Different data + same hashCode = collision
		 */
	}
}
