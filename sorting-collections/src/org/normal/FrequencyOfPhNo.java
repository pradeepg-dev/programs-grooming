package org.normal;

public class FrequencyOfPhNo {
	public static void main(String[] args) {
		int[] ar = { 9, 9, 8, 9, 3, 9, 8, 3, 4, 9 };

		int big = Integer.MIN_VALUE;
		for (int i = 0; i < ar.length; i++) {
			if (ar[i] > big)
				big = ar[i];
		}
		System.out.println();
		int[] count = new int[big + 1];

		for (int i = 0; i < ar.length; i++) {
			count[ar[i]]++;
		}
		for (int i = 0; i < count.length; i++) {
			if (count[ar[i]] != 0) {
				System.out.println(ar[i] + "--->" + count[ar[i]]);
				count[ar[i]] = 0;
			}
		}

	}
}
