package Grooming.String;

import java.util.Scanner;

public class CheckNumorNot {
	public static void main(String[] args) {
		System.out.println("pls enter");
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		boolean rs = isFormat(str);
		if (rs)
			System.out.println(str + " Is complete Number");
		else
			System.out.println(str + " Is Not a complete Number");
	}

//1 st way :
	private static boolean isFormat(String str) {// 125k
		boolean rs = false;
		char[] ar = str.toCharArray();
		for (int i = 0; i < ar.length; i++) {
			if (ar[i] >= '0' && ar[i] <= '9') {
				rs = true;
			} else {
				rs = false;
				break;
			}
		}
		return rs;

	}

	// 2 nd way :
/*
	  
	  private static boolean isFormat1(String str) {
		try {
			int rs = Integer.parseInt(str);
			return true;
		} catch (Exception e) {
			return false;
		}

	}
	  	
	 
*/
	

}
