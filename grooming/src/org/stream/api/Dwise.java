package org.stream.api;

public class Dwise {
	public static void main(String[] args) {
		int d = 989398349;
		String str = Integer.toString(d);
		int count = 0;
		while (d != 0) {
			int n = d % 10;
			boolean rs = isPresent(n);
			if (rs) {
				count++;
			}
			d = d / 10;
		}
		System.out.println(count);
		System.out.println(str.length());
		if (count == str.length()) {
			System.out.println("VALID");
		} else {
			System.out.println("Not VALID");
		}

	}

	private static boolean isPresent(double n) {

		for (int i = 0; i <= 9; i++) {
			if (n == i) {
				return true;
			}
		}
		return false;
	}
}
