package org.map;

import java.util.LinkedHashMap;

public class Frequency2 {
	public static void main(String[] args) {
		String str = "Yes im a indian";
		char[] ar = str.toCharArray();
		LinkedHashMap<Character, Integer> hm = new LinkedHashMap<>();
		for (int i = 0; i < ar.length; i++) {
			if (hm.containsKey(ar[i])) {
				hm.put(ar[i], hm.get(ar[i]) + 1);
			} else {
				hm.put(ar[i], 1);
			}
		}

		for (int i = 0; i < hm.size(); i++) {

		}
	}
}
