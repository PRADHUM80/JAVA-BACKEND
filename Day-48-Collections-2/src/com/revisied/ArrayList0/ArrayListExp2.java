package com.revisied.ArrayList0;

import java.util.ArrayList;

public class ArrayListExp2 {

	public static void main(String[] args) 
	{
	
		/**
		 * Capacting --> is depends upon pass The Arguments..
		 * 
		 * new ArrayList<String>(100); -- Size of array is VAlue but PAssing the value is capacity.
		 * 
		 *  1. ArrayList
						- It is a predefined class in Java.
						- It stores multiple elements dynamically.
						- It belongs to the java.util package.
			
			2. <String>
						- It is called a Generic type.
						- It specifies that the ArrayList stores only String values.
						
			3. list
						- It is a reference variable.
						- It refers to the ArrayList object.
						
			4. =
						- It is an assignment operator.
						- It assigns the created object reference to list.
						
			5. new
						- It is a keyword.
						- It creates an object in heap memory.
						
			6. ArrayList<String>(100)
							- It calls the ArrayList constructor.
							- 100 specifies the initial capacity of the internal array.
			
			
			Q1. How does ArrayList work internally?

			Answer: ArrayList internally uses a dynamic Object array. When the array becomes full, 
			it creates a bigger array and copies the existing elements.	
							
							
		 */
//		100 means initial capacity is 100, NOT that the ArrayList already contains 100 elements.
		ArrayList<String> list = new ArrayList<String>(100);

		list.add("JAVA");
		list.add("PYTHON");
		list.add("SQL");
		
		list.add("DEVOPS");

	System.out.println(list);

	}

}
