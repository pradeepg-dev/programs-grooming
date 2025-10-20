package Grooming;

public class PrintOfArmStrongNosBtw2 {
	public static void main(String[] args) {
		int n1 = 1;
		int n2 = 1000;
		getArmStrongs(n1, n2);
	}

	private static void getArmStrongs(int n1, int n2) {
		System.out.println("armstrong no's between " + n1 + " to " + n2 + " are :");
		for (int i = n1; i <= n2; i++) {
			if (isArmStrongNo(i))
				System.out.println(i);
		}
	}

	private static boolean isArmStrongNo(int n) {// 153
		int sum = 0;
		int temp = n;
		int count = getCount(n);// 3
		while (n != 0) {
			int d = n % 10;
			int pow = getPow(d, count);
			sum = sum + pow;
			n = n / 10;
		}

		if (temp == sum)
			return true;
		else
			return false;
	}

	private static int getPow(int d, int count) {
		int pow = 1;
		for (int i = 1; i <= count; i++) {
			pow = pow * d;
		}
		return pow;
	}

	private static int getCount(int n) {
		int count = 0;
		while (n != 0) {
			int d = n % 10;
			count++;
			n = n / 10;
		}
		return count;
	}
}
