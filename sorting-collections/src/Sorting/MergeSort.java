package Sorting;

import java.util.Arrays;

public class MergeSort {
	public static void sort(int[] arr, int l, int m, int h) {
		int[] L = new int[m - l + 1];
		int[] R = new int[h - m];
		// adding the data inside left sub array
		int k = l;
		for (int i = 0; i < L.length; i++) {
			L[i] = arr[k];
			k++;
		}
		// adding the data inside left sub array
		for (int i = 0; i < R.length; i++) {
			R[i] = arr[k];
			k++;
		}

		k = l;

		int i = 0, j = 0;
		// merge the data
		while (i < L.length && j < R.length) {

			if (L[i] < R[j]) {
				arr[k++] = L[i++];
			} else if (R[j] < L[i]) {
				arr[k++] = R[j++];
			}
		}
		while (i < L.length) {
			arr[k++] = L[i++];
		}
		while (j < R.length) {
			arr[k++] = R[j++];
		}

	}
// lowest,highest
	public static void merge(int[] arr, int l, int h) {
		if (l < h) {
			int mid = (l + h) / 2;
			merge(arr, l, mid);// left sub array
			merge(arr, mid + 1, h);// right sub array
			sort(arr, l, mid, h);
		}
	}

	public static void main(String[] args) {
		int[] ar = { 4, 2, 1, 0, 5, 6, 8, 10 };
		merge(ar, 0, ar.length - 1);
		System.out.println(Arrays.toString(ar));

	}

}
