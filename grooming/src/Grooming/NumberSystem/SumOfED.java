package Grooming.NumberSystem;

import java.util.Scanner;

public class SumOfED {
	public static void main(String[] args) {
		System.out.println("enter a no ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		getEvenDSUm(n);
	}

	private static void getEvenDSUm(int n) {
		int sum = 0;
		while (n != 0) {
			int d = n % 10;
			if (d % 2 == 0) {
				sum = sum + d;
			}
			n = n / 10;
		}
		System.out.println("Even digits count is  " + sum);
	}

}
