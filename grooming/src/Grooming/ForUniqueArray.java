package Grooming;


public class ForUniqueArray {
	static int c;
	public static void main(String[] args) {
		int[] ar = { 2, 5, 1, 2, 5, 4, 2, 5 };
		int max = ar[0];
		for (int i = 0; i < ar.length; i++) {
			if (ar[i] > max)
				max = ar[i];
		}
		int[] count = new int[max + 1];
		
		for (int i = 0; i < ar.length; i++) {
			count[ar[i]]++;
		}

		for (int i = 0; i < count.length; i++) {
			if (count[ar[i]] != 0) {
				System.out.print(ar[i]);
				count[ar[i]] = 0;
				
			}
		}
//		int[] nar=new int[c];int k=0;
//		
//		for(int o:nar)
//			System.out.println(o);
		
	}
}
