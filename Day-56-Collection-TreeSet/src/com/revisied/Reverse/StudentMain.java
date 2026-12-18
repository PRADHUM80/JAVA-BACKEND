package com.revisied.Reverse;

import java.util.TreeSet;

public class StudentMain {

	public static void main(String[] args) {
		
		TreeSet<Student> students = new TreeSet<>();
		students.add(new Student(101, "Amit"));
        students.add(new Student(105, "Ravi"));
        students.add(new Student(102, "Neha"));
        students.add(new Student(100, "Karan"));
        
        System.out.println(students);
	}

}
