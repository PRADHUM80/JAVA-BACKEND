package com.revisied.Itrator1.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Mobile {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		
		list.add("Iphone");
		list.add("Samsung");
		list.add("Redmi");
		list.add("Moto");
		
		Iterator<String> itr = list.iterator();
		while(itr.hasNext())
		{
			String product = itr.next();
			System.out.println(product);
			
			list.remove(0);
			
//			list.set(0, "VIVO");
//			System.out.println(product);
			//Set Allwoed Hai but Remove nhe Agr Remove Hota Hai to ConcurrentModificationException hoga.
			
			
//			itrator cannot be Modify Showing Error 
			/**
			 * Exception in thread "main" java.util.ConcurrentModificationException
	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
	at com.revisied.Itrator1.list.Mobile.main(Mobile.java:21)

			 */
		}
	}
}
