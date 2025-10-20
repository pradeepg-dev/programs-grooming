package org.j;

public class Recursion {

	public static int getSum(int n) {
		int sum = 0;

		if (n == 1) {
			return 1;
		} else {
			sum = n + getSum(n - 1);
		}
		return sum;
	}

	public static void main(String[] args) {
		System.out.println(getSum(100));
	}
}
