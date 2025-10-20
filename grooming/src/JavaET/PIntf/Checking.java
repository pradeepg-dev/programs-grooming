package JavaET.PIntf;

import java.util.Scanner;

public interface Checking {
	public static void main(String[] args) {
		System.out.println("hi");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1 st no");
		int a = sc.nextInt();
		System.out.println("Enter 2 nd no");
		int b = sc.nextInt();
		System.out.println("Total is " + (a + b));

	}
}
