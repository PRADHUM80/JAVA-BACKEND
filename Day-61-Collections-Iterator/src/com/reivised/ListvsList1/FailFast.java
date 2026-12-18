package com.reivised.ListvsList1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FailFast {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		list.add("Delhi");
		list.add("BLR");
		list.add("GURUGRAM");
		list.add("AHM");
		
		Iterator<String> itr = list.iterator();
		
		while(itr.hasNext())
		{
			String element = itr.next();
//			Remove
			list.remove(2);
//			list.set(2, "Patna");
			System.out.println(element);
		}
	}
	
	/**
	 * Delhi
Exception in thread "main" java.util.ConcurrentModificationException
	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
	at com.reivised.ListvsList1.FailFast.main(FailFast.java:21)


Due To Fail-Fast.

Fail-Fast-> if u are Add/Remove The Elements While Collection is Being Iterated(Structure Change ) and it Will Throw an Exception.

	 */
}
