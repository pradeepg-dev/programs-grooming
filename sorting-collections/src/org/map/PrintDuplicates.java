package org.map;

import java.util.*;

public class PrintDuplicates {
	public static void main(String[] args) {
		int[] ar = { 10, 5, 10, 2, 0, 5 };
		LinkedHashMap<Integer, Integer> hm = new LinkedHashMap<>();

		for (int i = 0; i < ar.length; i++) {

			if (hm.containsKey(ar[i])) {
				hm.put(ar[i], hm.get(ar[i]) + 1);
			} else {
				hm.put(ar[i], 1);
			}
		}

		Set<Integer> s = hm.keySet();

		for (Integer ele : s) {
			if (hm.get(ele) > 1)
				System.out.println(ele + "-" + hm.get(ele));
		}

		System.out.println("		----		");
		for (Map.Entry<Integer, Integer> ent : hm.entrySet()) {
			if (ent.getValue() > 1)
				System.out.println(ent);
		}

	}
}
