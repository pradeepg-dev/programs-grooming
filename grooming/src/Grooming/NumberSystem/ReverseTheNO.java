package Grooming.NumberSystem;

import java.util.Scanner;

public class ReverseTheNO {
	public static void main(String[] args) {
		System.out.println("enter a no ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rs = getReverse(n);
		System.out.println("before reversing: " + n);
		System.out.println("after reversing: " + rs);
	}

	public static int getReverse(int n) {
		int rev = 0;
		while (n != 0) {// 120
			int d = n % 10;
			rev = rev * 10 + d;//0
			n = n / 10;
		}
		return rev;

	}
}
