package com.revisied.Comparator;

public class Student 
{
	int id;
	String name;
	int marks;
	
	public Student(int id, String name, int marks) 
	{
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

//	toString() is used to convert an object into a readable text format.
	@Override
	public String toString() 
	{
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}
	
	/**
	 * - Comparator is used to define custom sorting logic.
- It is passed through the TreeSet constructor.
- TreeSet uses compare() to arrange objects.
- If compare() returns 0, TreeSet considers objects duplicates.
- toString() only makes output readable; it does not sort objects.

TreeSet<Student> set = new TreeSet<>(
    (s1, s2) -> s1.name.compareTo(s2.name)
);



Comparator → custom sorting
Comparable → default sorting
toString() → readable printing
compare() == 0 → duplicate in TreeSet



	 */
	
	
	
}
