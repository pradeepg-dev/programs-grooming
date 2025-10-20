
public class Quiz11 {
	public static void main(String[] args) {
		int[] ar = { 1,2,3,4 };
		boolean result = sum28(ar);
		System.out.println(result);
	}

	public static boolean sum28(int[] ar) {
		int sum = 0;
		for (int e : ar) {
			if (e==2) {
				sum = sum + e;
			}
		}
		if (sum == 8) {
			return true;
		} else {
			return false;
		}
	}
}
