package org.gp;

public class Main4 {

	public static void main(String[] args) {
//		int[] ar = { 2, 3, 1,1,4};//true
		int[] ar = { 3,2,1,0,4 };//false
		m1(ar);
	}

	private static void m1(int[] ar) {
		for (int i = 0; i < ar.length; i++) {
			if (m2(i, ar[i], ar.length)) {
				System.out.println("true");
				return;
			}
		}
		System.out.println("false");

	}

	private static boolean m2(int index, int element, int length) {

		if (length - 1 == index) {
			return false;
		}

		if (length - (index + 1) <= element) {
			return true;
		} else {
			return false;
		}

	}

}
