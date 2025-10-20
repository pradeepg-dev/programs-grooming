package Grooming.String;

import java.util.HashMap;
import java.util.Map;

public class UniqueNames {
	public static void main(String[] args) {
		String[] ar = { "abc", "abc", "def", "xyz" };
		method(ar);

	}

	private static void method(String[] ar) {
		Map<String, Integer> hm = new HashMap<>();

		for (int i = 0; i < ar.length; i++) {

			if (hm.containsKey(ar[i])) {
				hm.put(ar[i], hm.get(ar[i]) + 1);
			} else {
				hm.put(ar[i], 1);
			}
		}

		for (Map.Entry<String, Integer> entry : hm.entrySet()) {
//			if (entry.getValue() == 1) {
			System.out.println(entry.getKey() + " " + entry.getValue());
//			}
		}
	}
}
