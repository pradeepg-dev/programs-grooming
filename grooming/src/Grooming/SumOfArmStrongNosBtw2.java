package Grooming;

public class SumOfArmStrongNosBtw2 {
	public static void main(String[] args) {
		int n1 = 150;
		int n2 = 160;
		getSumOfArmStrongs(n1, n2);
	}

	private static void getSumOfArmStrongs(int n1, int n2) {
		int sum = 0;
		for (int i = n1; i <= n2; i++) {
			if (isArmStrongNo(i))
				sum = sum + i;
		}
		System.out.println("Total sum of the armstrong no's is  : " + sum);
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
