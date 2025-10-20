package org.gp;

import java.util.ArrayList;

public class ArrayListt extends ArrayList {
	static ArrayListt al = new ArrayListt();

	@Override
	public boolean add(Object e) {
		if (!al.contains(e))
			super.add(e);

		return true;
	}

	public static void main(String[] args) {
		al.add(10);
		al.add(10);
		al.add(10);

		System.out.println(al);

	}
}
