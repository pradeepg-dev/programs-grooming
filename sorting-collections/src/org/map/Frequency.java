package org.map;

import java.util.LinkedHashMap;

public class Frequency {
	public static void main(String[] args) {
		String str = "I am a good boy";
		char[] ar = str.toCharArray();
		LinkedHashMap<Character, Integer> hm = new LinkedHashMap<>();
		for (int i = 0; i < ar.length; i++) {
			if (!hm.containsKey(ar[i]))
				hm.put(ar[i], 1);
			else {
				int n = hm.get(ar[i]);
				hm.put(ar[i], n + 1);
			}
		}
		System.out.println(hm);
	}
}
