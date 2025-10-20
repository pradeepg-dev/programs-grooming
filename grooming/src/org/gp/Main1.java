package org.gp;

import java.util.ArrayList;

public class Main1 {

	public static void main(String[] args) {
		ArrayList<Integer> al1 = new ArrayList<Integer>();
		al1.add(10);
		al1.add(20);
		m1(al1);
		System.out.println(al1);

	}

	public static void m1(ArrayList al1) {
		al1.add("bangalore");
	}
}
