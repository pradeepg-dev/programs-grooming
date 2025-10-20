package Sorting;

public class MS {
	public static void main(String[] args) {
		int[] ar = { 6, 40, 50, 70 };
		int[] br = { 5, 30, 77 };
		int[] cr = new int[ar.length + br.length];
		int i = 0, j = 0, k = 0;
		while (i < ar.length && j < br.length) {

			if (ar[i] < br[j]) {
				cr[k++] = ar[i++];
			} else if (br[j] < ar[i]) {
				cr[k++] = br[j++];
			}
		}
		while (i < ar.length) {
			cr[k++] = ar[i++];
		}
		while (j < br.length) {
			cr[k++]=br[j++];
		}

		for (int e : cr)
			System.out.println(e);

	}
}
