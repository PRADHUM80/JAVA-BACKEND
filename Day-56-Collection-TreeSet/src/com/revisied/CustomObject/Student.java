package com.revisied.CustomObject;

public class Student implements Comparable<Student>
{
	String stdName;
	int rollNo;
	
	public Student(String stdName, int rollNo) 
	{
		super();
		this.stdName = stdName;
		this.rollNo = rollNo;
	}

	@Override
	public int compareTo(Student s) {
		
		System.out.println("Comparing (new) : " + this.stdName + ", against existing" + s.stdName);
		System.out.println("Result is : " + this.stdName.compareTo(s.stdName));
		
		return this.stdName .compareTo(s.stdName) ;
	}
	
}
