package org.gp;

public class Main5 implements Gaadi {

	public static void main(String[] args) {
		Gaadi.s2();
	}

}

interface Gaadi {

	private static void s1() {
		System.out.println("side stand");
	}
 static void s2() {
		System.out.println("side stand..");
	}
}