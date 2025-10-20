package org.collections;

public class Student {
	Name n;
	int age;

	public static void main(String[] args) {
		Student s1 = new Student();
		s1.age = 21;
		s1.n = new Name("pradeep", "yadav", "golla");

		System.out.println(s1);
	}

	@Override
	public String toString() {
		return n.fname+" " + "" + age;
	}
}