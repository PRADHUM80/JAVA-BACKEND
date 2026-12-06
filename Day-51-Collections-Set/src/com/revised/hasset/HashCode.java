package com.revised.hasset;

// Let Suppose
class Person
{
	
	
}
public class HashCode {

	public static void main(String[] args) 
	{
	
//		Store in Stack
		String city1 = "Chennai";  //1887669656--> Apply For Some ForMula --> 8th index..
		String city2 = "Chennai";
		
//		hasCode From The Object..
		int hash1 = city1.hashCode();
		int hash2 = city2.hashCode();
		
		System.out.println(hash1);
		System.out.println(hash2);
		
//		Object of Person OR Store in HEAP.
		Person p1 = new Person();
		Person p2 = new Person();
		
		System.out.println(p1.hashCode());
		System.out.println(p2.hashCode());

	}

}
