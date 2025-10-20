package JavaET.PIntf;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RemoveEx {
	public static void main(String[] args) {
		List l = new ArrayList<>();

		l.add(10);
		l.add("abc");
		l.add("abc");
		l.add(20);
		l.add("abc");
		l.add(40);
		l.add(10);
		l.add("def");
		l.remove("abc");
		l.remove(Integer.valueOf(10));
//		System.out.println(l.remove("abc"));
		System.out.println(l);

		Scanner sc = new Scanner(System.in);
		char c = sc.next().charAt(0);
		System.out.println(c);
	}
}
