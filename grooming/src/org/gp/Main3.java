package org.gp;

interface Vehicle {
	void speedUp();

	void slowDown();

	default void stand() {
		System.out.println("side stand");
	}

	static void s1() {
		System.out.println("side stand");
	}
}

class Bike implements Vehicle {

	static void s1() {
		System.out.println("side stand");
	}

	@Override
	public void speedUp() {

	}

	@Override
	public void slowDown() {

	}

	public void stand() {
		System.out.println("center stand");
	}
}

class Car implements Vehicle {

	@Override
	public void speedUp() {

	}

	@Override
	public void slowDown() {

	}
}

class Scooty implements Vehicle {

	@Override
	public void speedUp() {

	}

	@Override
	public void slowDown() {
	}

	public void stand() {
		System.out.println("side stand");
	}
}

public class Main3 {

}
