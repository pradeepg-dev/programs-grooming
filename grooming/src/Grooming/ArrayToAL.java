package Grooming;

import java.util.*;

public class ArrayToAL {
	public static void main(String[] args) {
		String[] ar = { "pradeep", "jspiders", "qspiders" };
		String[] ar1 = { "pradeep", "Kspiders", "Uspiders" };

		Set s = new HashSet<>();
		Collections.addAll(s, ar);
		Collections.addAll(s, ar1);
		ArrayList l = new ArrayList<>(s);

		System.out.println(l);
	}
}
