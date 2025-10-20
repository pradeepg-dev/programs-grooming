package AllSortinggs;

import java.util.Arrays;

public class Bubble {
	public static void main(String[] args) {
		int[] ar = { 5, 2, 1, 4, 3 };
		for (int i = 0; i < ar.length; i++) {
			for (int j = 0; j < ar.length -1; j++) {
				if (ar[j] > ar[j + 1]) {
					int temp = ar[j];
					ar[j] = ar[j + 1];
					ar[j + 1] = temp;

				}
			}
		}
		System.out.println(Arrays.toString(ar));
	}
}
