package JavaET.lambda;

@FunctionalInterface
interface Calci {
	int add(int a, int b);
}

public class Test1 {
	public static void main(String[] args) {
		Calci c1 = (a, b) -> a + b;

		int res = c1.add(10, 20);
		System.out.println(res);
	}
}
