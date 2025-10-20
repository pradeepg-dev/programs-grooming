package Grooming.NumberSystem;

import java.util.Scanner;

public class SumOfDigitsInNum {
	public static void main(String[] args) {
		System.out.println("enter a no ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		getDigSum(n);
	}

	private static void getDigSum(int n) {
		int sum = 0;
		while (n != 0) {
			int d = n % 10;
			sum = sum + d;
			n = n / 10;

		}
		System.out.println("Total sum is : " + sum);
	}
}
