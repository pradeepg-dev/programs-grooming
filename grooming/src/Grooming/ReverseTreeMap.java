package Grooming;

import java.util.*;

public class ReverseTreeMap {
	public static void main(String[] args) {
		HashMap<String, Integer> hm = new HashMap<>();
		hm.put("pradeep", 10);
		hm.put("sai", 20);
		hm.put("thulasi", 30);

		TreeMap<String, Integer> tm = new TreeMap(Collections.reverseOrder());
		tm.putAll(hm);
		tm.forEach((k, v) -> {
			System.out.println(k + "--" + v);
		});
	}
}
