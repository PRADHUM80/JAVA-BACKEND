package com.contracts.between.Equal.HashCode;

import java.util.HashSet;

public class EmployeeMain {

	public static void main(String[] args) 
	{
		Employee emp1 = new Employee("01", "pp");
		Employee emp2 = new Employee("02", "pk");
		Employee emp3 = new Employee("01", "pp");
		Employee emp4 = new Employee("03", "mk");
		
		HashSet<Employee> set = new HashSet<Employee>();
		set.add(emp1);
		set.add(emp2);
		set.add(emp3);
		set.add(emp4);
		
		System.out.println(set.size()); // 4
		System.out.println(emp1.equals(emp3)); // false
		System.out.println(emp1 == emp2); // false
		System.out.println(emp1.hashCode() + " , " + emp2.hashCode() + ", " + emp3.hashCode() + ", " + emp4.hashCode());

		/**
		 * Without Override EqualMethods And HashCode
		 * Output:
		 * 	4
			false
			false
			498931366 , 2060468723, 622488023, 1933863327

		 */
		
		/**
		 * After Override Both Equals Methods And HashCode
		 * Output
		 * 	3
			true
			false
			258 , 258, 258, 258
			
			Duplicate Not Equals
			emp1 equals e3 == true
			hashCode Same -- 258
		 */
	}

}
