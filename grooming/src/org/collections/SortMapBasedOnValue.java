package org.collections;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class SortMapBasedOnValue {
	public static void main(String[] args) {

		Map<Integer, String> m = new ConcurrentHashMap<>();
		m.put(23, "pradeep");
		m.put(8, "pavani");
		m.put(11, "purushotham");
		m.put(3, "vennela");
		System.out.println(m);
		System.out.println("*****************");
//		TreeMap tm = new TreeMap<>(m);
//		System.out.println(tm);

		List<Map.Entry<Integer, String>> al = new ArrayList<>(m.entrySet());
		Collections.sort(al, (e1, e2) -> e1.getValue().compareTo(e2.getValue()));
		System.out.println(al);

	}
}
