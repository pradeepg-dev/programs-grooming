package JavaET.MR;

import java.util.Date;
import java.util.function.Supplier;

public class SUpplierDate {
	public static void main(String[] args) {
		Supplier<Date> s = Date::new;

		System.out.println(s);
	}
}
