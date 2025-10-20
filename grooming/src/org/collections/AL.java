package org.collections;

import java.util.*;

public class AL {
	public static void main(String[] args) {
		// Create an ArrayList of integers
		List<Integer> al = new ArrayList<>();

		// Add elements to the ArrayList
		al.add(1);
		al.add(2);
		al.add(3);
		al.add(4);
		al.add(50);
		al.add(50);
		al.add(50);
		al.add(50);
		al.remove(Integer.valueOf(50));
		System.out.println(al);

	}
}
