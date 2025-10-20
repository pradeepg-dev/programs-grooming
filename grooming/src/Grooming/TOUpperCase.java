package Grooming;

public class TOUpperCase {
	public static void main(String[] args) {
		String str = "I am a pakisthani";
		toUpperCase(str);
	}

	private static void toUpperCase(String str) {
		char[] ch = str.toCharArray();
		for (int i = 0; i < ch.length; i++) {
			if (ch[i] >= 'a' && ch[i] <= 'z') {
				ch[i] = (char) (ch[i] - 32);
			}
		}
		System.out.println(new String(ch));
	}
}
