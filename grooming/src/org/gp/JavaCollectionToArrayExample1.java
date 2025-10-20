package org.gp;

import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.ConcurrentLinkedQueue;

public class JavaCollectionToArrayExample1 {
	static int j = 1;

	public static void main(String[] args) {
		Collection<Character> collection = new ConcurrentLinkedQueue();
		for (char i = 'A'; i <= 'Z'; i++) {
			collection.add(i);
		}
		System.out.print("Values : ");
		Object[] a = collection.toArray();
		System.out.println(Arrays.toString(a));

	}
}