package JavaET.PIntf;

import java.util.function.*;

public class Test {
	public static void main(String[] args) {
		Predicate<Integer> p1 = n -> {
			return n % 2 == 0;

		};
		System.out.println(p1.test(10));

		// ----------

		Function<Integer, Integer> f1 = n -> n * n;
		System.out.println(f1.apply(10));

		// ----------
		
		Function<Integer, Boolean> f2 = n -> n>25;
		System.out.println(f2.apply(10));

		// ----------

		Consumer<Integer> c1 = n -> System.out.println("Doubled value is: " + (n + n));
		c1.accept(5);

		// -----------

		Supplier<Integer> s1 = () -> {
			var sum = 0;
			for (int i = 1; i <= 100; i++) {
				sum = sum + i;
			}
			return sum;
		};

		System.out.println(s1.get());

	}
}
