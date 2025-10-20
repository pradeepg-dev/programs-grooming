package org.j;

public class Recursion2 {

	public static int getFact(int n) {
		int fact = 1;
		if (n == 1) {
			return 1;
		} else {
			fact = n * getFact(n - 1);
		}
		return fact;
	}

	public static void main(String[] args) {
		System.out.println(getFact(5));
	}
}
