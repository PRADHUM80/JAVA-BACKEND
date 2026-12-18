package com.revisied.Comparator1;

public class Student 
{
	int rollNumber;
	String studentName;
	
	public Student(int rollNumber, String studentName) 
	{
		super();
		this.rollNumber = rollNumber;
		this.studentName = studentName;
	}

	@Override
	public String toString() {
		return "Student [rollNumber=" + rollNumber + ", studentName=" + studentName + "]";
	}
	
	
	
}
