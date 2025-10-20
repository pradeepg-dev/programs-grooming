package Grooming;

public class ReplaceWithSpecialChar {
	public static void main(String[] args) {
		String str = "I am an indian";
		char c = '*';

		replace(str, c);
	}

	public static void replace(String str, char c) {

		str = str.toLowerCase();
		char[] ar = str.toCharArray();

		for (int i = 0; i < ar.length; i++) {
			if (ar[i] == 'a' || ar[i] == 'e' || ar[i] == 'i' || ar[i] == 'o' || ar[i] == 'u') {
				ar[i] = c;
			}

		}
		System.out.println(new String(ar));
	}
}
