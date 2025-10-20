package Grooming.array;

import java.util.Arrays;
import java.util.Scanner;

public class Merge2Arrays {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter first array size");
		int n1 = sc.nextInt();
		int[] ar1 = new int[n1];
		System.out.println("enter the " + n1 + " elements");
		for (int i = 0; i < ar1.length; i++) {
			ar1[i] = sc.nextInt();
		}

		System.out.println("enter second array size");
		int n2 = sc.nextInt();
		int[] ar2 = new int[n1];
		System.out.println("enter the " + n2 + " elements");
		for (int i = 0; i < ar2.length; i++) {
			ar2[i] = sc.nextInt();
		}

		int[] newArray = new int[ar2.length + ar2.length];
		int k = 0;
		for (int i = 0; i < ar1.length; i++) {
			newArray[k++] = ar1[i];
		}
		for (int i = 0; i < ar2.length; i++) {
			newArray[k++] = ar2[i];
		}
		System.out.println(Arrays.toString(newArray));

	}
}
