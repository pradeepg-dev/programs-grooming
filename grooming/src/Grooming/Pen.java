package Grooming;

public class Pen {

	private static Pen p1 = null;

	private Pen() {

	}

	public static Pen getPen() {
		if (p1 == null) {
			p1 = new Pen();
		}
		return p1;
	}

	public static void main(String[] args) {
		Pen p2 = Pen.getPen();
		System.out.println(p2.hashCode());
		Pen p3 = Pen.getPen();
		System.out.println(p3.hashCode());

		Pen p4 = new Pen();
		System.out.println(p4.hashCode());

	}
}
