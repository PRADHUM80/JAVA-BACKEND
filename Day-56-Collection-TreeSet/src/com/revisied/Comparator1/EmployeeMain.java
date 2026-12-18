package com.revisied.Comparator1;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class EmployeeMain 
{
	public static void main(String[] args) 
	{
		
		Comparator<Employee> salaryComparator = (e1, e2) -> Double.compare(e1.salary, e2.salary);
		
		Set<Employee> employees = new TreeSet<>(salaryComparator);
		
		employees.add(new Employee(1, "Ankit", 50000));
        employees.add(new Employee(2, "Rahul", 70000));
        employees.add(new Employee(3, "Amit", 40000));
        employees.add(new Employee(4, "Ravi", 60000));

        System.out.println(employees);
	}
}
