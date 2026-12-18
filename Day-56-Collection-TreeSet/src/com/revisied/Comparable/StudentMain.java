package com.revisied.Comparable;

import java.util.Set;
import java.util.TreeSet;

public class StudentMain {

	public static void main(String[] args) 
	{
		Set<Student> students = new TreeSet<>();

        students.add(new Student(103, "Rahul"));
        students.add(new Student(101, "Ankit"));
        students.add(new Student(102, "Amit"));
        students.add(new Student(101, "Ravi"));

        System.out.println(students);
//		output-> [Student [id=101, name=Ankit], Student [id=102, name=Amit], Student [id=103, name=Rahul]]
//        Because 101 already exists, another student with id = 101 is not added.
	}

}
