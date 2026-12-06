package com.forcliy.HashColission;

import java.util.HashSet;

public class EmployeeMain {

	public static void main(String[] args) 
	{
		Employee emp1 = new Employee(1, "Pradhum");
		Employee emp2 = new Employee(2, "Ankit");
		Employee emp3 = new Employee(3, "Rahul");
		Employee emp4 = new Employee(4, "Raj");
		Employee emp5 = new Employee(5, "Banti");
		Employee emp6 = new Employee(6, "Bitu");
		Employee emp7 = new Employee(7, "Pankaj");
		Employee emp8 = new Employee(8, "Sahwaj");
		Employee emp9 = new Employee(9, "Lakshmi");
		
		
		HashSet<Employee> set = new HashSet<Employee>(64);
		
		set.add(emp1);
		set.add(emp2);
		set.add(emp3);
		set.add(emp4);
		set.add(emp5);
		set.add(emp6);
		set.add(emp7);
		set.add(emp8);
		set.add(emp9);
		
		System.out.println(set.size());
		
		
		/**
		 * Treeify
		 * Rule 1. Minimum Capacity = 64
		 * Rule 2 = In One index have More Than 8 times Collision at smae index.
		 * 
		 * 
		 * Q1 Why do all students go into the same bucket?
		 * ANS:- Bcz All students same bucket mein jaate hain kyunki unka hashCode() same return kar raha hai:
		 * 
		 * Q2 
		 * 
	Q7. 8. What happens when the number of nodes decreases?
			ANS:-  Jab same bucket ke nodes **6 ya usse kam** ho jaate hain, to HashMap **TreeNode ko wapas normal Node (linkedlist) **                  mein convert kar sakta hai.
		 * 
		 */
		

	}

}
