package org.gp;

import java.util.Scanner;

public class Valid_No {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the input");
		String str = sc.nextLine();
		if (isByte(str) || isShort(str) || isInteger(str) || isDouble(str)) {
			System.out.println(str + " is a number");
		} else {
			System.out.println(str + " is not a number");
		}
	}

	private static boolean isDouble(String str) {
		try {
			double d = Double.parseDouble(str);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	private static boolean isInteger(String str) {
		try {
			int a = Integer.parseInt(str);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	private static boolean isShort(String str) {
		try {
			short s = Short.parseShort(str);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	private static boolean isByte(String str) {
		try {
			byte b = Byte.parseByte(str);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

}
