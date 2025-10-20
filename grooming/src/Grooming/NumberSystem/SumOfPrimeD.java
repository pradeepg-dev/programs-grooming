package Grooming.NumberSystem;

import java.util.Scanner;

public class SumOfPrimeD {
	public static void main(String[] args) {
		System.out.println("enter a no ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		getSumOfPrimeD(n);

	}

	private static void getSumOfPrimeD(int n) {
		PrimeOrNot ref = new PrimeOrNot();
		int sum = 0;
		while (n != 0) {// 1234
			int d = n % 10;
			if (ref.isPrime(d)) {
				sum = sum + d;
			}
			n = n / 10;
		}
		System.out.println("sum of prime no are : " + sum);
	}
}
