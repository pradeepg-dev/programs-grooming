package org.stream.api;

import java.util.Scanner;

public class Ac {
	public static void main(String[] args) {
		System.out.println("Enter a 4 digit no");
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int rs = m1(n);
		System.out.println(rs);

	}

	private static int m1(int n) {
		int rs = getCount(n);
		int output = 0;
		if (rs == 4) {
			output = n + 1;
		}
		return output;
	}

	private static int getCount(int n) {
		int count = 0;
		while (n != 0) {
			count++;
			n = n / 10;
		}
		return count;
	}
}
