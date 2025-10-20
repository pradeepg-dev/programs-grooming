package Grooming;

public class PrimeOrNot {
	public static void main(String[] args) {
		int n = 5;
		if (isPrime(n))
			System.out.println(n + " is a prime no");
		else
			System.out.println(n + " is not a prime no");
	}

	private static boolean isPrime(int n) {
		for (int i = 2; i < n; i++) {
			if (n % i == 0)
				return false;
		}

		return true;

	}
}
