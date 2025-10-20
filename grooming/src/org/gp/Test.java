package org.gp;

import java.util.ArrayList;
import java.util.Collections;

public class Test {
	public static void main(String[] args) {
		ArrayList<Person> list = new ArrayList<>();

		Person p1 = new Person("Pradeep", 23);
		Person p2 = new Person("Abc", 20);
		Person p3 = new Person("Xyz", 30);

		list.add(p1);
		list.add(p2);
		list.add(p3);
		Collections.sort(list, new NameComparator());

		for (Person p : list) {
			System.out.println(p);
		}

	}
}
