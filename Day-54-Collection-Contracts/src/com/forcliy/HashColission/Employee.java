package com.forcliy.HashColission;

public class Employee 
{
	int  id;
	String name;
	
	public Employee(int id, String name) 
	{
		super();
		this.id = id;
		this.name = name;
	}
	
	public int hashCode()
	{
		return 10;
	}
}
