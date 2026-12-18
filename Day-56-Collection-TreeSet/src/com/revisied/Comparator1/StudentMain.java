package com.revisied.Comparator1;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class StudentMain 
{
	public static void main(String[] args) {
		
		Comparator<Student> rollNumberComparator = (s1, s2) -> Double.compare(s1.rollNumber, s2.rollNumber);
		
		Set<Student> students = new TreeSet<>(rollNumberComparator);
		
		students.add(new Student(103, "Rahul"));
        students.add(new Student(105, "Ankit"));
        students.add(new Student(102, "Amit"));
        students.add(new Student(104, "Vikas"));

        System.out.println(students);
	}
}
