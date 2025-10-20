import java.util.HashMap;

public class Quiz12 {
	public static void main(String[] args) {
		String str = "abcdABCDabcd";

		getCount(str);

	}

	public static void getCount(String str) {
		HashMap<Character, Integer> hs = new HashMap<>();

		char[] ar = str.toCharArray();

		for (int i = 0; i < ar.length; i++) {
			if (hs.containsKey(ar[i])) {
				hs.put(ar[i], hs.get(ar[i]) + 1);
			} else {
				hs.put(ar[i], 1);
			}
		}
		System.out.println(hs);

	}
}
