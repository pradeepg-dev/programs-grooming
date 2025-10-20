package org.j;

import java.util.*;

public class CharCount {
	public static void main(String[] args) {
		String str = "abcdABCDabcd";
		charCount(str);

	}

	private static void charCount(String str) {
		Map<Character, Integer> m = new HashMap<>();
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			if (m.containsKey(c)) {
				m.put(c, m.get(c) + 1);
			} else {
				m.put(c, 1);
			}
		}
		System.out.println(m);
	}
}
