package JavaET.MR;

import java.util.function.*;

interface Addable {
	void add(int a, int b);
}

public class Test implements Addable {
	public static void main(String[] args) {
		BiFunction<Integer, Integer, Integer> f1 = (a, b) -> {
			return Math.max(a, b);

		};

		System.out.println(f1.apply(10, 20));

		// --
		BiFunction<Integer, Integer, Integer> ref = Math::max;
		System.out.println(ref.apply(10, 20));

		Function<Integer, Double> function = Math::sqrt;
		System.out.println(function.apply(16));

		// ----------

		Test t = new Test();

		Addable a1 = t::add;

		a1.add(10, 90);

	}

	@Override
	public void add(int a, int b) {
		System.out.println(a + b);

	}
}
