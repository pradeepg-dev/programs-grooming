package org.stream.api;

import java.util.*;

public class DuplicateElements {
	public static void main(String args[]) {
		List<Integer> myList = Arrays.asList(10, 15, 8, 49, 25, 98, 98, 32, 15);
		Set<Integer> set = new HashSet();// 98,15

		for (Integer e : myList) {
			if (set.add(e)) {
			} else {
				System.out.println(e);
			}
		}
	}
}