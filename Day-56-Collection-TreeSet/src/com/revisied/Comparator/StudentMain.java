package com.revisied.Comparator;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class StudentMain {

	public static void main(String[] args) 
	{
//		Ascending Order ..
		Comparator<Student> marksComparator = (s1, s2) -> s1.marks - s2.marks;
		
		Set<Student> stdudents = new TreeSet<Student>(marksComparator);
		stdudents.add(new Student(01, "Pradhum", 90));
		stdudents.add(new Student(02, "Ankit", 80));
		stdudents.add(new Student(03, "Sahwaj", 85));
		
		System.out.println(stdudents);
		
		Comparator<Student> nameComparator = (s1, s2) -> s1.name.compareTo(s2.name);
		Set<Student> student = new TreeSet<Student>(nameComparator);
		student.add(new Student(11, "Rahul", 60));
		student.add(new Student(01, "Pradhum", 90));
		student.add(new Student(02, "Ankit", 80));
		student.add(new Student(03, "Sahwaj", 85));
		System.out.println(student);

	}

}
