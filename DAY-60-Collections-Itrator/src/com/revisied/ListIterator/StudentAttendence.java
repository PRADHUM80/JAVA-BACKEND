package com.revisied.ListIterator;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class StudentAttendence {

	public static void main(String[] args) {
		
		List<String> std = new ArrayList<String>();
		std.add("Rahul");
		std.add("Amit");
		std.add("Absent");
		std.add("Neha");
		std.add("Absent");
		
		ListIterator<String> itr = std.listIterator();
		
		while(itr.hasNext())
		{
			String student = itr.next();
			
			if(student.equals("Absent"))
			{
				itr.set("Present");
			}
			
		}
		
		System.out.println(std);
		
	}
}
