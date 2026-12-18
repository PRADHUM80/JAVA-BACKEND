package com.revisied.ListIterator;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Update {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		
		list.add("Java");
		list.add("py");
		list.add("c++");
		list.add("Js");
		list.add("Sql");
		
		ListIterator<String> itr = list.listIterator();
		
		while(itr.hasNext())
		{
			String language = itr.next();
			
			if(language.equals("c++"))
			{
				itr.set("c#");
			}
		}

		System.out.println(list);  //[Java, py, c#, Js, Sql]

	}

}
