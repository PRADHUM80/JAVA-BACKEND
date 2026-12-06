package com.contracts.between.Equal.HashCode;

public class Customer 
{
	String firstName;
	String lastName;
	String email;
	
	public Customer(String firstName, String lastName, String email) 
	{
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}
	
	@Override //Equal MEthods...
	public boolean equals(Object obj)
	{
		Customer c = (Customer) obj;
		return c.firstName .equals(this.firstName) & c.lastName .equals(this.lastName) & c.email.equals(this.email);
		
	}
	/**
	 * this means c1
		obj means c4
		Customer c = (Customer) obj; converts obj into a Customer object
		c.firstName means c4.firstName
		this.firstName means c1.firstName
	 */
	// If Commentout Equals Methods Then debubgging showing table and Next element ..
	public int hashCode()
	{
		return this.firstName .hashCode() + this.lastName .hashCode() + this.email.hashCode();
	}
}
