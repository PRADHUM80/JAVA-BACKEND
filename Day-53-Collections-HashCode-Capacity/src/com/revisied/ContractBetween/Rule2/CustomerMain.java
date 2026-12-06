package com.revisied.ContractBetween.Rule2;

import java.util.HashSet;
import java.util.Set;

public class CustomerMain {

	public static void main(String[] args) 
	{
		
		Customer c1 = new Customer("Pradhum", "Kumar", "pk@123.com");
		Customer c2 =  new Customer("Sahwaj", "Ansari", "sa@13.com");
		Customer c3 = new Customer("Ankit", "Kumar", "ak@123.com");
		Customer c4 =  new Customer("Pradhum", "Kumar", "pk@123.com");
		
		Set<Customer> set = new HashSet<Customer>();
		
		set.add(c1);
		set.add(c2);
		set.add(c3);
		set.add(c4);
		
		System.out.println(set.size()); // 4
		
		System.out.println(c1.equals(c4)); // False without override.
		/**
		 * After Overide get --> True --> c1.equals c4...
		 * @Override
		public boolean equals(Object obj)
		{
		Customer c = (Customer) obj;
		return c.firstName.equals(this.firstName) & c.lastName.equals(this.lastName) & c.email.equals(this.email);
		
		 */
		
		System.out.println(c1.hashCode() + " , " + c4.hashCode()); // 498931366 , 1933863327 wihout override
		
		/**
		 * After Overide HashCode get --> Same HAshCode..
		 * -1649901777 , -1649901777
		 * 
		 * public int hashCode()
		{
		return this.firstName.hashCode() + this.lastName.hashCode() + this.email.hashCode();
		}
		 */
		
		
		/**
		 * Both OverRide 
		 * size --> 3 bcz Conisder Duplicate . before Override print 4.
		 * equal --> true;
		 * hashCode -->  Same -- -1649901777 , -1649901777
		 */
		

	}

}
