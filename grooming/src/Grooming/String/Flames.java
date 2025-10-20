package Grooming.String;

import java.util.Scanner;

public class Flames {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name : ");
		String n1 = sc.nextLine();
		System.out.println("Enter other name : ");
		String n2 = sc.nextLine();
		String result = findRelation(n1, n2);
		System.out.println(n1 + " and " + n2 + " Relationship is : " + result);

	}

	private static String findRelation(String str1, String str2) {
		char[] ar = { 'F', 'L', 'A', 'M', 'E', 'S' };

		int main = str1.length() + str2.length();// 16
		int rs = main % ar.length;
		String op = null;
		switch (rs) {
		case 0:
			return op = "Friends";
		case 1:
			return op = "Lovers";
		case 2:
			return op = "Affectionate";
		case 3:
			return op = "Marriage";
		case 4:
			return op = "Enemies";
		case 5:
			return op = "Siblings";
		}
		return op;

	}
}
