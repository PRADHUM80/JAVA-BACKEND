package com.revisied.TreeMap1;

import java.util.TreeMap;

public class EmployeeMain {

	public static void main(String[] args) 
	{
		
		TreeMap<Employee, String> map = new TreeMap<Employee, String>();
		
		map.put(new Employee(103, "Rahul"), "Java Developer");
        map.put(new Employee(101, "Amit"), "Backend Developer");
        map.put(new Employee(102, "Sneha"), "Frontend Developer");
        
        for(Employee employee : map.keySet())
        {
        		System.out.println(employee + " -> " + map.get(employee));
        }
	}

}
