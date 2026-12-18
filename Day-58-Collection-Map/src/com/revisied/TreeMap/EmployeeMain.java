package com.revisied.TreeMap;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class EmployeeMain 
{

	public static void main(String[] args) 
	{
		Comparator<Employee> idComparator =(e1, e2) -> e1.id- e2.id;
		
		Map<Employee, String> map = new TreeMap<Employee, String>(idComparator);
		
		Employee emp1 = new Employee(01, "Raja");
		
		Employee emp2 = new Employee(02, "Rani");
		
		Employee emp3 = new Employee(01, "Ankit");
		
		Employee emp4 = new Employee(04, "Akash");
		
		map.put(emp1, "Java Developer");
		map.put(emp2, "Py Developer");
		map.put(emp3, "Frontend Dev");
		map.put(emp4, "HR");
		
		System.out.println(map);
	}

}
