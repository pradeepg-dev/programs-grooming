package Grooming.String;

public class RepeatContWord {
	public static void main(String[] args) {
		String str = "Developer working along with another Developer to Develop the Java Code as a backend Developer";
		String sub = "Developer";
		char[] ar = str.toCharArray();
		int count = 0;
		String temp = "";
		for (int i = 0; i < str.length(); i++) {
			if (ar[i] != ' ') {
				temp = temp + ar[i];
			} else {
				boolean rs = isgot(temp, sub);   
				temp = "";
				if (rs)
					count++;
			}
		}
		if (isgot(temp, sub))
			count++;

		System.out.println(count);

	}

	private static boolean isgot(String temp, String sub) {
		if (temp.equals(sub))
			return true;
		else
			return false;
	}
}
