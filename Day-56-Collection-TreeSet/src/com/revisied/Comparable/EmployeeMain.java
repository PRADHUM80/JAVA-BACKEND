package com.revisied.Comparable;

import java.util.TreeSet;
import java.util.Set;

public class EmployeeMain 
{
	public static void main(String[] args) 
	{
		Set<Employee> employee = new TreeSet<Employee>();
		employee.add(new Employee(01, "Pradhum"));
		employee.add(new Employee(02, "Rahul"));
		employee.add(new Employee(01, "Raju"));
		employee.add(new Employee(03, "Snehel"));
		
		System.out.println(employee);
	}
}
