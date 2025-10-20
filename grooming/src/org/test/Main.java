package org.test;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the first array size");
		int s1 = sc.nextInt();
		int[] ar1 = new int[s1];
		System.out.println("enter the " + s1 + " elements");
		for (int i = 0; i < ar1.length; i++) {
			ar1[i] = sc.nextInt();
		}

		System.out.println("enter the second array size");
		int s2 = sc.nextInt();
		int[] ar2 = new int[s2];
		System.out.println("enter the " + s2 + " elements");
		for (int i = 0; i < ar2.length; i++) {
			ar2[i] = sc.nextInt();
		}

		int[] ar = getDuplicates(ar1, ar2);
//		System.out.println(Arrays.toString(ar));

		getFrequency(ar);

	}

	private static void getFrequency(int[] ar) {

		boolean[] br = new boolean[ar.length];

		for (int i = 0; i < ar.length; i++) {
			if (br[i] == false) {
				int count = 1;
				for (int j = i + 1; j < ar.length; j++) {
					if (ar[i] == ar[j]) {
						count++;
						br[j] = true;
					}
				}
				System.out.println(ar[i] + "--->" + count);
			}
		}

	}

	private static int[] getDuplicates(int[] ar1, int[] ar2) {
		ArrayList al = new ArrayList<>();
		for (int i = 0; i < ar1.length; i++) {
			boolean rs = isContains(ar2, ar1[i]);
			if (rs == true) {
				al.add(ar1[i]);
			}
		}

		int[] ar = new int[al.size()];
		for (int i = 0; i < al.size(); i++) {
			ar[i] = (int) al.get(i);
		}
		return ar;

	}

	private static boolean isContains(int[] ar, int ele) {

		for (int i = 0; i < ar.length; i++) {
			if (ar[i] == ele) {
				return true;
			}
		}
		return false;

	}

}
