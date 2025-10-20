package org.j;

public class RepeatEnd {
	public static void main(String[] args) {
		String str = "Hello";
		int n = 3;
		repeatEnd(str, n);
	}

	private static void repeatEnd(String str, int n) {
		String sb = str.substring(str.length() - n);
		String temp = "";
		for (int i = 1; i <= n; i++) {
			temp = temp + sb;
		}
		System.out.println(temp);
	}
}
