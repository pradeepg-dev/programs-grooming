package Grooming.NumberSystem;

import java.util.Scanner;

public class PrimeOrNot {
	public static void main(String[] args) {
		System.out.println("enter a no to check prime or not");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		boolean rs = isPrime(n);
		if (rs)
			System.out.println("Given no is Prime");
		else
			System.out.println("Given no is Not a Prime");
	}

	public static boolean isPrime(int n) {
		if (n == 1)
			return false;
		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}
}
