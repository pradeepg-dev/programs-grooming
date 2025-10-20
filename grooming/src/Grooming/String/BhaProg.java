package Grooming.String;

public class BhaProg {
	public static void main(String[] args) {
		String str = "chaduvukunte job vasthaadi";
		int count = 0;
		String temp = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch == 'b' || ch == 'c' || ch == 'd' || ch == 'f' || ch == 'g' || ch == 'h' || ch == 'j' || ch == 'k'
					|| ch == 'l' || ch == 'm' || ch == 'n' || ch == 'o' || ch == 'p' || ch == 'q' || ch == 'r'
					|| ch == 's' || ch == 't' || ch == 'v' || ch == 'w' || ch == 'x' || ch == 'y' || ch == 'z') {
				count++;
			}

		}
		if (count > 3) {
			for (int i = 0; i < str.length(); i++) {
				char ch = str.charAt(i);
				if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
					temp = temp + " ";
				} else {
					temp = temp + ch;
				}
			}
		}
		System.out.println(temp);
	}
}
