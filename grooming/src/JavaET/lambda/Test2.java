package JavaET.lambda;

@FunctionalInterface
interface Calci1 {
	void add(int a, int b);

	default void subtract(int a, int b) {
		System.out.println(a - b);

	}

	default void multi(int a, int b) {
		System.out.println(a * b);

	}

	static void div(int a, int b) {
		System.out.println(a % b);

	}
}

public class Test2 implements Calci1 {
	public static void main(String[] args) {
		Calci1 c = (a, b) -> {
			System.out.println(a + b);

		};

		c.add(5, 6);

		Test2 t = new Test2();
		t.subtract(10, 10);
		t.multi(10, 10);
		Calci1.div(100, 2);

	}

//	@Override
//	public void add(int a, int b) {
//		// TODO Auto-generated method stub
//		
//	}
}
