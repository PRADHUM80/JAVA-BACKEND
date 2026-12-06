package com.revisied.HashCode.Capacity;

import java.util.HashSet;
import java.util.Set;

public class Driver 
{
	public static void main(String[] args) 
	{
		Set<String> set = new HashSet<String>(100);
//		Default Capacity --> 16
//		LoadFactor Default --> 0.75 OR 75%
//		Thresold --> 12
		
		
		set.add("BLR1");
		set.add("BLR2");
		set.add("BLR3");
		set.add("BLR4");
		set.add("BLR5");
		set.add("BLR6");
		set.add("BLR7");
		set.add("BLR8");
		set.add("BLR9");
		set.add("BLR10");
		set.add("BLR11");
		set.add("BLR12");
		
		System.out.println(set);
		
//		if u want to add elements Capacity --> Double.
//		if u want to add one more Elements .. then change the position after adding elements
		set.add("BLR13");
		
	}
}
