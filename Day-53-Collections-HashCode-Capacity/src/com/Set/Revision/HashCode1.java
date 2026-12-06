package com.Set.Revision;

public class HashCode1 {

	public static void main(String[] args) 
	{
		String city1 = "Bihar";
		String city2 = "Patna";
		
//		HashCode --> retrun a Integer
		int hash1 = city1.hashCode();
		System.out.println(hash1); // 64183506 how ...?
		
		int hash2 = city2.hashCode();
		System.out.println(hash2); // 76886390
		
		/** Internal Working Of Find HashCode...
		 * int hash = key.hashCode();
			int spreadHash = hash ^ (hash >>> 16);
			int index = (capacity - 1) & spreadHash;
			
			spreadHash helps reduce collisions and makes HashSet operations faster.
		 */
		
	}

}
