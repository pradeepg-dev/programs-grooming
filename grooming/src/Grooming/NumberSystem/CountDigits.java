package Grooming.NumberSystem;

import java.util.Scanner;

public class CountDigits {
	public static void main(String[] args) {
		System.out.println("enter a no ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int rs = getDigCount(n);
		System.out.println("total digit count in : "+rs);

	}

	private static int getDigCount(int n) {
		int count = 0;
		while (n != 0) {// 1234
			n = n / 10;
			count++;

		}
		return count;
	}
}
