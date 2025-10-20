package Grooming.String;

public class Dummy1 {
	public static void main(String[] args) {
//		System.out.println(011);
//		System.out.println(0==false);

		String str = "abac";

		getOcc(str);
	}

	private static void getOcc(String str) {
		char[] ar = str.toCharArray();
		int[] count = new int[128];

		for (int i = 0; i < ar.length; i++) {
			count[ar[i]]++;
		}

		for (int i = 0; i < count.length; i++) {
			if (count[i] >= 2) {
				System.out.print((char) i);

			}
		}

	}
}
