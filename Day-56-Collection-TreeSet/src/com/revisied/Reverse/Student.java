package com.revisied.Reverse;

public class Student implements Comparable<Student>
{
	int id;
	String name;
	
	public Student(int id, String name) 
	{
		super();
		this.id = id;
		this.name = name;
	}

	@Override
	public int compareTo(Student s) {

//		return Integer.compare(this.id, s.id); //[100 - Karan, 101 - Amit, 102 - Neha, 105 - Ravi]
		
//		Reverse Order..
		return Integer.compare(s.id, this.id); //[105 - Ravi, 102 - Neha, 101 - Amit, 100 - Karan]
	}
	
	@Override
	public String toString()
	{
		return id + " - " + name;
	}
	
	
	
}
