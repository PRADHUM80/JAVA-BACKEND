package com.revised.practice;

import java.util.HashSet;
import java.util.Scanner;

public class Student {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		HashSet<String> std = new HashSet<String>();
		
//		Eneter A Number
		System.out.println("Enter a  Students Number : ");
		int n = sc.nextInt();
		sc.nextLine();
		
		
//		Add Name 
		for(int i = 1; i <= n; i++)
		{
			System.out.print("Enter student name " + i + ": ");
            std.add(sc.nextLine());
		}
		
		System.out.println("Enter name to Search: ");
		String searchName = sc.nextLine();
		
//		Find contains...
		if (std.contains(searchName)) 
		{
            System.out.println(searchName + " is present.");
        } else 
        {
            System.out.println(searchName + " is not present.");
        }

		/**
		 * students.add(name) → O(1) average
			students.contains(name) → O(1) average
			Adding n student names → O(n)
			Overall time complexity → O(n)
			Space complexity → O(n)
		 */
	}

}
