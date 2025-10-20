package Grooming;

public class ToLowerCase {
	public static void main(String[] args) {
		String str = "i am a PAKISTHANI";
		toLowerCase(str);
		getLowerCase(str);
	}

	private static void toLowerCase(String str) {
		char[] ch = str.toCharArray();
		for (int i = 0; i < ch.length; i++) {
			if (ch[i] >= 'A' && ch[i] <= 'Z') {
				ch[i] = (char) (ch[i] + 32);
			}
		}
		System.out.println(new String(ch));
	}

	private static void getLowerCase(String str) {
		String temp = "";
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			if (c >= 'A' && c <= 'Z') {
				temp = temp + (char) (c + 32);
			} else {
				temp = temp + c;
			}
		}
		System.out.println(temp);
	}
}
