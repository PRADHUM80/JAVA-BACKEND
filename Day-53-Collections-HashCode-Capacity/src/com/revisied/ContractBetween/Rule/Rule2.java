package com.revisied.ContractBetween.Rule;

public class Rule2
{
	public static void main(String[] args) 
	{
		String s1 = "FB";
		String s2 = "Ea";
		
	
		System.out.println(s1.hashCode() + " " + s2.hashCode()); // Always true.
		
		System.out.println(s1.equals(s2)); // False --> MAy be true.
		
	}
}
