package com.revisied.Comparable;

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
	public int compareTo(Student o) 
	{
		return this.id - o.id; // Sort By Id
//		return this.name.compareTo(o.name);
//		return this.id .compareTo(o.id);
	}

	@Override
	public String toString() 
	{
		return "Student [id=" + id + ", name=" + name + "]";
	}
	
		
}
