package org.collections;

public class Employee {
	Name n;
	int sal;

	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.n = new Name("Raghu", "sir", "bp");
		e1.sal = 1000;
		dispalay(e1);
	}

	private static void dispalay(Employee e1) {
		System.out.println(e1.n.fname);
		System.out.println(e1.sal);
	}
}
