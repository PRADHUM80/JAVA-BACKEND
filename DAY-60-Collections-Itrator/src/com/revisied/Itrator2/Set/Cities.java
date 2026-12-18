package com.revisied.Itrator2.Set;

import java.util.HashSet;
import java.util.Iterator;

public class Cities {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		
		set.add("Ara");
		set.add("Bux");
		set.add("Gaya");
		set.add("Bhagalpur");
		
		Iterator<String> itr = set.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
	}
}
