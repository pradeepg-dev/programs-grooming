package Grooming.String;

public class CustomSubString {
	public static void main(String[] args) {
		String mn = "ILOVEINDIA";
		String result = substring(mn, 1, 4);
		System.out.println(result);
	}

	private static String substring(String str, int s, int e) {

		String temp = "";
		for (int i = 0; i < str.length(); i++) {
			if (i >= s && i < e) {
				temp = temp + str.charAt(i);
			}
		}

		return temp;
	}
}
