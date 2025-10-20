package Sorting;

public class DivideTheArray {
	public static void main(String[] args) {
		int[] ar = { 6, 40, 50, 70, 5, 30, 1, 77 };

		int l = 0;
		int h = ar.length - 1;
		int m = (l + h) / 2;

		int[] L = new int[m - 0 + 1];
		int[] R = new int[h - m];
		int k = 0;
		for (int i = 0; i < L.length; i++) {
			L[i] = ar[k++];
		}
		for (int i = 0; i < R.length; i++) {
			R[i] = ar[k++];
		}

		for (int e : ar)
			System.out.print(e + " ");
		System.out.println();
		for (int e : L)
			System.out.print(e + " ");
		System.out.println();
		for (int e : R)
			System.out.print(e + " ");

	}
}
