package Grooming.String;

public class GetFrequency {
	public static void main(String[] args) {
		String str = "aabbccdddf";
		getFrequency(str);

	}

	private static void getFrequency(String str) {
		int[] count = new int[128];

		char[] ar = str.toCharArray();

		for (int i = 0; i < ar.length; i++) {
			count[ar[i]]++;
		}
		for (int i = 0; i < 128; i++) {
			if (count[i] != 0) {
				System.out.println((char) (i) + "--" + count[i]);
			}
		}
	}
}
