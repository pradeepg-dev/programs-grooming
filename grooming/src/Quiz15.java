import java.util.Optional;
import java.util.TreeSet;
import java.util.stream.Stream;

public class Quiz15 {
public static void main(String[] args) {
	Optional op=Stream.of(9,5,8,7,4,9,2,11,10,3)
			.filter(n->n>10).filter(n->n%5==0)
			.findFirst();
	System.out.println(op);
	
	TreeSet s=new TreeSet<>();
	s.add(10);
	s.add(5);
	s.add(12);
	System.out.println(s.first());
	
	String str=null;
	System.out.println(str);
//	System.out.println(str.toString());
}
}
