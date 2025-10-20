
public class Quiz13 {
	public static void main(String[] args) {
		String str = "bat";

		boolean result = hasBad(str);
		System.out.println(result);

	}

	public static boolean hasBad(String str) {
		// bad
		if (str.length() < 3) {
			return false;
		} else if (str.substring(0, 3).equals("bad")) {
			return true;
		} else if (str.length() > 3) {
			if (str.substring(1, 4).equals("bad")) {
				return true;
			}
		}
		return false;
	}
}
