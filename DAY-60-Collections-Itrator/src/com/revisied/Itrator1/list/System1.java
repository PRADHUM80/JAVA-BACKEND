package com.revisied.Itrator1.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class System1 {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		
		list.add("Laptop");
		list.add("Mouse");
		list.add("Keyboard");
		list.add("Charger");
		list.add("Monitor");
		
		Iterator<String> itr = list.iterator();
		while(itr.hasNext())
		{
			String product = itr.next();
			System.out.println(product);
//			java.lang.System.out.println(product);
		}
	}
}
