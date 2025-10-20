package org.gp;

import java.util.HashMap;
import java.util.Map;

public class Question {
	public static void main(String[] args) {
		/*
		 * String s="welcome to effigo effigo offers procurement solution" print words
		 * whose count is 1 using java 8 stream
		 * 
		 */

		String str = "welcome to effigo effigo offers procurement solution";

		String[] ar = str.split(" ");

		HashMap<String, Integer> hm = new HashMap<>();

		for (int i = 0; i < ar.length; i++) {
			if (hm.containsKey(ar[i])) {
				hm.put(ar[i], hm.get(ar[i]) + 1);

			} else {
				hm.put(ar[i], 1);
			}
		}

		for (Map.Entry<String, Integer> e : hm.entrySet()) {

			if (e.getValue() == 1) {
				System.out.println(e);
			}
		}

	}

}
