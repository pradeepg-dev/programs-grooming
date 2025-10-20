import java.util.LinkedList;
import java.util.ListIterator;

public class Quiz2 {
	public static void main(String[] args) {
		LinkedList al = new LinkedList<>();
		al.add("10");
		al.add("20");
		al.add("30");
		al.add(null);
		al.add("40");
		System.out.println(al);
		ListIterator itr = al.listIterator(al.size());
		while (itr.hasPrevious()) {
			System.out.println(itr.previous());
		}
	}
}
