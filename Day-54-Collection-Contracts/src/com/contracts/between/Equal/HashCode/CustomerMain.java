package com.contracts.between.Equal.HashCode;

import java.util.*;

public class CustomerMain {

	public static void main(String[] args) 
	{
		Customer c1 = new Customer("Pradhum", "Kumar", "Pradhum443@gmail.com");
		Customer c2 = new Customer("Ankit", "Kumar", "Ak123@gmail.com");
		Customer c3 = new Customer("Sahwaj", "Ansari", "Sk123@gmail.com");
		Customer c4 = new Customer("Pradhum", "Kumar", "Pradhum443@gmail.com");
		
		Set<Customer> set = new HashSet<Customer>();
		
		set.add(c1);
		set.add(c2);
		set.add(c3);
		set.add(c4);
		
		System.out.println(set.size());
		
		System.out.println(c1.equals(c4));
		
		System.out.println(c1.hashCode() + " , " + c4.hashCode());
		
		
		/**
		 * Without override
			Agar equals() aur hashCode() override nahi karte, Java Object class ke methods use karta hai.
			
			Java objects ko unke memory address/reference ke basis par compare karta hai.
			Customer c1 = new Customer(...);
			Customer c4 = new Customer(...);
			
			Dono ka data same hai, lekin dono alag objects hain.
			
			Isliye:
			c1.equals(c4)   // false
			
			HashSet dono ko store karega:
			set.size() = 4
		 */
		
		/**
		 * With override
			Jab aap equals() aur hashCode() override karte ho, to aap Java ko batate ho:
			Customer ko uske firstName, lastName aur email se compare karo.
			
			Ab:
			c1.equals(c4)   // true
			
			Aur dono ka hash code bhi same hota hai.
			
			HashSet c4 ko duplicate samajhkar store nahi karta:
			set.size() = 3
			
			Simple difference
			Without override:
			Same data, different objects → duplicate allowed
			
			With override:
			Same data, same logical customer → duplicate not allowed
			
			Isliye custom objects ke liye equals() aur hashCode() dono override karna zaroori hota hai.
		 */

	}

}
