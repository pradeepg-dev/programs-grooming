import java.util.ArrayList;
import java.util.List;

public class Stream_Prog {
	public static void main(String[] args) {

		List<Integer> l = new ArrayList<>();
		l.add(10);
		l.add(20);
		putSomeMore(l);

		System.out.println(l);
	}

	private static void putSomeMore(List l) {
		l.add("pradeep");

	}
}
