package Grooming;

public class SumOfPrimeBtw2no {
	public static void main(String[] args) {
		int n1 = 10;
		int n2 = 50;
		sumOfPrimes(n1, n2);
	}

	private static void sumOfPrimes(int n1, int n2) {
		int sum = 0;
		for (int i = n1; i <= n2; i++) {
			if (isPrime(i))
				sum = sum + i;
		}
		System.out.println("Total sum of primes is : " + sum);

	}

	private static boolean isPrime(int n) {
		for (int i = 2; i < n; i++) {
			if (n % i == 0)
				return false;
		}

		return true;

	}
}
