package Grooming;

import java.util.*;

public class ReverseSet {
	public static void main(String[] args) {
		TreeSet<Number> ts = new TreeSet<>(Collections.reverseOrder());
		ts.add(20);
		ts.add(2);
		ts.add(5);
		ts.add(1);
		System.out.println(ts);

	}
}
