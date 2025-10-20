package Grooming.array;

import java.util.Arrays;

public class ReplaceEveryElementWithTehirDIgits {
	public static void main(String[] args) {
		int[] ar = { 512, 46, 15, 46, 1, 2, 10, 6 };

		System.out.println(Arrays.toString(ar));
		int[] rs = getReplace(ar);
		System.out.println(Arrays.toString(rs));

	}

	private static int[] getReplace(int[] ar) {
		for (int i = 0; i < ar.length; i++) {
			int res = getResult(ar[i]);
			ar[i] = res;
		}
		return ar;

	}

	private static int getResult(int n) {
		int x = n;
		int sum = 0;
		if (n > 9) {
			while (n != 0) {
				int d = n % 10;
				sum = sum + d;
				n = n / 10;
			}
			return sum;

		}
		return x;

	}
}
