package Grooming;

//public class NullPE {
//	public static void main(String[] args) {
//		String str = null;
//		if (str.equals("pradeep")) {
//			System.out.println("yes");
//		} else {
//			System.out.println("No");
//		}
//
//	}
//}

class NullPE {
	public static void main(String[] args) {
		try {
			System.out.println(10 / 0);
		} catch (ArithmeticException e) {
			throw new NullPointerException();
		}
	}
}
