package ccom.reivised.FailFast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RemoveEvenNumber {

	public static void main(String[] args) {
		
		List<Integer> num = new ArrayList<Integer>();
		num.add(10);
		num.add(15);
		num.add(20);
		num.add(25);
		num.add(30);
		num.add(35);
		
//		Iterator
		Iterator<Integer> itr = num.iterator(); // Internally -->  expectedModCount = list.modCount;
		
		
		while(itr.hasNext())
		{
			int number = itr.next();
			System.out.println(number);// 10, 15, 20, 25, 30, 35
			
			//Remove The Elements..
			if (number % 2 == 0)
			{
                itr.remove();
            }
		}
		
		System.out.println(num); // [15, 25, 35]
	}
}
