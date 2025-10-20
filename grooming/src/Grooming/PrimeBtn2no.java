package Grooming;

public class PrimeBtn2no {
	public static void main(String[] args) {
		int n1 = 10;
		int n2 = 50;
		getPrimes(n1, n2);
	}

	private static void getPrimes(int n1, int n2) {

		for (int i = n1; i <= n2; i++) {
			if (isPrime(i))
				System.out.println(i);
		}

	}

	private static boolean isPrime(int n) {
		for (int i = 2; i < n; i++) {
			if (n % i == 0)
				return false;
		}

		return true;

	}
}
