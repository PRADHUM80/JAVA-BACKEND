package com.forcliy.HashColission;

import java.util.HashSet;

public class StudentMain {

public static void main(String[] args) {
		
		HashSet<Student> std = new HashSet<Student>(64);
		
		for(int i = 1; i <= 9; i++)
		{
			std.add(new Student(i));
		}
		
		System.out.println("Size : " + std.size()); // Line no 10 Debugging treeify
		
	}
}
