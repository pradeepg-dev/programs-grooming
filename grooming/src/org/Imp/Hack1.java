package org.Imp;

import java.util.Scanner;

public class Hack1 {
	public static void main(String[] args) {
		int n1 = 10;
		double d1 = 5.5;
		String str1 = " is a good boy";

		Scanner sc = new Scanner(System.in);

		int userInputInt = sc.nextInt();
		System.out.println(n1 + userInputInt);

		double userInputDouble = sc.nextDouble();
		System.out.println(d1 + userInputDouble);

		sc.nextLine(); // Consume the newline character left by nextDouble()

		String userInputString = sc.nextLine();
		System.out.println(userInputString + str1);
	}
}
