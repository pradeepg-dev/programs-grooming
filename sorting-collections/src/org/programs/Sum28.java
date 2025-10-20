package org.j;

public class Sum28 {
	public static void main(String[] args) {
		int[] ar = { 2, 5, 4, 2, 2, 4, 2 };
		System.out.println(sum28(ar));
	}

	private static boolean sum28(int[] ar) {
		int sum = 0;
		for (int i = 0; i < ar.length; i++) {
			if (ar[i] == 2) {
				sum = sum + ar[i];
			}
		}
		if (sum == 8)
			return true;
		else
			return false;
	}
}
