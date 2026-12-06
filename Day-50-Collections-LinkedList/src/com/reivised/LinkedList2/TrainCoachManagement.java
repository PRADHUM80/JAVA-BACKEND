package com.reivised.LinkedList2;

import java.util.LinkedList;

public class TrainCoachManagement {

	public static void main(String[] args) 
	{
		LinkedList<String> train = new LinkedList<String>();
		
//		Adding
		train.add("Coach 1");
		train.add("Coach 2");
		train.add("Coach 3");
		train.add("Coach 4");
		train.add("Coach 5");
		
		System.out.println("Train Coaches : " + train);
		
//		add coach Engine First
		train.addFirst("Engine");
		
//		add coach Last
		train.addLast("Break Van");
		
		System.out.println("After Adding: " + train);
		
		 // Remove first coach
        train.removeFirst();

        // Remove last coach
        train.removeLast();

        System.out.println("After Removing: " + train);

        // Get first and last coach
        System.out.println("First: " + train.getFirst());
        System.out.println("Last: " + train.getLast());
	}

}
