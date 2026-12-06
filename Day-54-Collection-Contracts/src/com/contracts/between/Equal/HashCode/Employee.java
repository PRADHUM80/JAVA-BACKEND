package com.contracts.between.Equal.HashCode;

public class Employee 
{
	String id;
	String name;
	
	
	public Employee(String id, String name) 
	{
		super();
		this.id = id;
		this.name = name;
		
	}
	
	@Override
	public boolean equals(Object obj)
	{
		Employee e = (Employee) obj;
		return e.id .equals(this.id) & e.name .equals(this.name);
	}
	
	@Override
	public int hashCode()
	{
		return 258;
	}
}
