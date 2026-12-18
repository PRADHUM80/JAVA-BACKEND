package com.reivised.FailSafe;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWrite {

	public static void main(String[] args) {
		
		CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<String>();
		
		list.add("BLR");
		list.add("DL");
		list.add("AHM");
		list.add("JP");
		
		Iterator<String> itr = list.iterator();
		while(itr.hasNext())
		{
			String element = itr.next();
			System.out.println(element);
			
			list.add("Bihar");
		}
		System.out.println(list);
		/**
		 * BLR
			DL
			AHM
			JP
			[BLR, DL, AHM, JP, Bihar, Bihar, Bihar, Bihar]
		 */
	}
}
