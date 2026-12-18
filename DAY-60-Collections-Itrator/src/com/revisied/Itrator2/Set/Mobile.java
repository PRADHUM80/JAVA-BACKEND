package com.revisied.Itrator2.Set;

import java.util.HashSet;
import java.util.Iterator;

public class Mobile {
	public static void main(String[] args) {
		
		HashSet<Integer> set = new HashSet<Integer>();
		
		set.add(100);
		set.add(200);
		set.add(300);
		set.add(400);
		
		Iterator<Integer> itr = set.iterator();
		
		while(itr.hasNext())
		{
//			itr.remove();
			System.out.println(itr.next());
		}
	}
}
