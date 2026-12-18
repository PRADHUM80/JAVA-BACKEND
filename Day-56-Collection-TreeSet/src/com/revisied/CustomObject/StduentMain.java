package com.revisied.CustomObject;

import java.util.Set;
import java.util.TreeSet;

public class StduentMain {

	public static void main(String[] args) 
	{
		
		Student s1 = new Student("Pradhum", 10);
		Student s2 = new Student("Sahwaj", 20);
		Student s3 = new Student("Ankit", 30);
		Student s4 = new Student("Pradhum", 10);
		Student s5 = new Student("Lakshmi", 50);
		
		Set<Student> set = new TreeSet<Student>();
		set.add(s1);
		set.add(s2);
		set.add(s3);
		set.add(s4);
		
//		System.out.println(set);
//		CustomObject.Student cannot be cast to class java.lang.Comparable (com.revisied.CustomObject.
//		Student is in unnamed module of loader 'app'; java.lang.Comparable is in module java.base of loader 'bootstrap')

		for(Student s : set)
		{
			System.out.println(s.stdName + ", " + s.rollNo);
		}
	}

}
