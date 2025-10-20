package org.gp;

public class PC {
	public static void main(String[] args) {
		int rs = getCount(10);
		System.out.println(rs);
	}

	private static int getCount(int n) {
		int count = 0;
		for (int i = 1; i < n; i++) {
			boolean rs = isPrime(i);
			if (rs)
				count++;
		}
		return count;

	}

	private static boolean isPrime(int n) {
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0)
				return true;
		}
		return false;

	}

}
