package Grooming;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		String[] ar = new String[n];
		for (int i = 0; i < ar.length; i++) {
			ar[i] = sc.next();
		}
		int count = 0;

		for (int i = 0; i < ar.length; i++) {
			if (ar[i].equalsIgnoreCase("pradeep")) {
				count++;
			} else if (ar[i].equalsIgnoreCase("mahesh")) {
				count++;
			} else if (ar[i].equalsIgnoreCase("chandu")) {
				count++;
			}
		}

		if (count != n) {
			System.out.println("names are not matching");
		} else {
			System.out.print("my friends are : ");
			for (int i = 0; i < ar.length; i++) {
				System.out.print(ar[i]);
				if (i < ar.length - 1)
					System.out.print(",");
			}
		}
	}
	
//	admin-name,phone,email,gst,password,dop
}
