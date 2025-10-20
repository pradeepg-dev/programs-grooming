package Grooming.array;

public class FrequencyOfEachChar {
//	public static void main(String[] args) {
//		int[] ar = { 2, 6, 5, 4, 1, 2, 0, 6 };
//
//		getFreq(ar);
//	}
//
//	private static void getFreq(int[] ar) {
//
//		boolean[] br = new boolean[ar.length];
//		for (int i = 0; i < ar.length; i++) {
//			if (br[i] == false) {
//				int count = 1;
//				for (int j = i + 1; j < ar.length; j++) {
//					if (ar[i] == ar[j]) {
//						count++;
//						br[j] = true;
//					}
//				}
//				System.out.println(ar[i] + "-->" + count);
//			}
//		}
//
//	}

//	public static void main(String[] args) {
//		String str = "AaILOVEINDIA";
//		char[] ar = str.toCharArray();
//		int[] count = new int[128];
//
//		for (int i = 0; i < ar.length; i++) {
//			count[ar[i]]++;
//		}
//		for (int i = 0; i < count.length; i++) {
//			if (count[i] != 0)
//				System.out.println((char) i + "==>" + count[i]);
//		}
//
//	
//	/*
//	 * 
//	 * A==>2 D==>1 E==>1 I==>3 L==>1 N==>1 O==>1 V==>1 a==>1
//	 * 
//	 */
//	}

//	

	public static void main(String[] args) {
		String str = "AaILOVEINDIA";
		char[] ar = str.toCharArray();
		int[] count = new int[128];

		for (int i = 0; i < ar.length; i++) {
			count[ar[i]]++;
		}
		
		for (int i = 0; i < ar.length; i++) {
			if (count[ar[i]] != 0) {
				System.out.println(ar[i] + "--->" + count[ar[i]]);
				count[ar[i]] = 0;
			}
		}
		
	}

}
