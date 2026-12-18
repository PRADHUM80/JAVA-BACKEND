package com.reivised.FailSafe;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Bag 
{
	public static void main(String[] args) 
	{
		List<String> items = new CopyOnWriteArrayList<String>();
		 items.add("Pen");
	     items.add("Book");
	     items.add("Bag");
	     items.add("Bottle");
	     
	     Iterator<String> itr = items.iterator();
	     
	     while(itr.hasNext())
	     {
	    	 	String item = itr.next();
	    	 	System.out.print(item); // PenBookBagBottle
	    	 	
	    	 	if(item.equals("Books")) 
	    	 	{
	    	 		items.add("NoteBook");
	    	 	}
	    	 	
	    	 	if(item.equals("Bag"))
	    	 	{
	    	 		items.remove("Bag");
	    	 	}
	     }
	     
	     System.out.println(items); // [Pen, Book, Bottle]

	}
}
