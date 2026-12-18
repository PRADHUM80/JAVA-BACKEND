package com.revisied.HashMap;

import java.util.HashMap;
import java.util.Map.Entry;

public class CountFrequenecy {

	public static void main(String[] args) 
	{
		
		String str = "programming";
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		
		for(int i = 0; i < str.length(); i++)
		{
			char ch =  str.charAt(i);
			
			if(map.containsKey(ch))
			{
				map.put(ch, map.get(ch) + 1);
			}
			else
			{
				map.put(ch, 1);
				
			}

		}
		for (Entry<Character, Integer> entry : map.entrySet()) {

            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
	}

//	Note: HashMap does not guarantee output order.
}
