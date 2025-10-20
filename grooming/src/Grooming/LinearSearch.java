package Grooming;

public class LinearSearch {
	public static void main(String[] args) {
		int[] ar = { 1, 3, 7, 1, 5, 4 };
		int ele = 13;
		search(ar, ele);
	}

	private static void search(int[] ar, int ele) {
		for (int i : ar) {
			if (i == ele) {
				System.out.println("true");
				return;
			}
		}
		System.out.println("false");
	}
}
