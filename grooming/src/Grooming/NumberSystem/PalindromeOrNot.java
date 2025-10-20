package Grooming.NumberSystem;

import java.util.Scanner;

public class PalindromeOrNot {
	public static void main(String[] args) {
		System.out.println("enter a no ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		boolean rs = isPalindrome(n);
		if (rs)
			System.out.println("Given no is Palindrom");
		else
			System.out.println("Given no is not a  Palindrom");
	}

	private static boolean isPalindrome(int n) {
		int temp = n;
		int rev = 0;
		while (n != 0) {
			int d = n % 10;
			rev = rev * 10 + d;
			n = n / 10;

		}
		return temp == rev;
	}
}
