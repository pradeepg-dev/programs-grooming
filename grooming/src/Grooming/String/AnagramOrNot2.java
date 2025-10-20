package Grooming.String;

public class AnagramOrNot2 {
	public static void main(String[] args) {
		String str1 = "1Aabc";
		String str2 = "cbaa1";
		boolean rs = isAnagram(str1, str2);
		if (rs) {
			System.out.println("Yes its a  Anagram");
		} else {
			System.out.println("No its not a Anagram");
		}
	}

	private static boolean isAnagram(String str1, String str2) {

		int[] ar1 = getFrequency(str1);
		int[] ar2 = getFrequency(str2);
		for (int i = 0; i < ar1.length; i++) {
			if (ar1[i] != ar2[i]) {
				return false;
			}
		}

		return true;
	}

	private static int[] getFrequency(String str) {
		int[] count = new int[128];

		char[] ar = str.toCharArray();

		for (int i = 0; i < ar.length; i++) {
			count[ar[i]]++;
		}
		return count;
	}

}
