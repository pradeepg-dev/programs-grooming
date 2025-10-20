package Grooming;

public class CountVowels {
	static int count = 0;

	public static void main(String[] args) {
		String str = "I am a pakisthani";
		getCount(str);
	}

	private static void getCount(String str) {
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'A' || c == 'E' || c == 'I' || c == 'O'
					|| c == 'U') {
				count++;
			}
		}
		System.out.println("Total vowels are : " + count);
	}

}
