package Grooming;

public class IntMicCustom {
	static int ind = 0;

	public static void main(String[] args) {
		String[] ar1 = { "pradeep", "jspiders", "qspiders" };
		String[] ar2 = { "pradeep", "Kspiders", "Uspiders" };

		String[] nar = new String[ar1.length + ar2.length];

		for (String s : ar1) {
			boolean rs = isContains(nar, s, ind);
			if (rs == false) {
				nar[ind] = s;
				ind++;
			}
		}

		for (String s : ar2) {
			boolean rs = isContains(nar, s, ind);
			if (rs == false) {
				nar[ind] = s;
				ind++;
			}
		}
		for (String str : nar) {
			if (str != null)
				System.out.print(str + " ");
		}

	}

	public static boolean isContains(String[] nar, String ele, int ind) {
		for (int i = 0; i < ind; i++) {
			if (nar[i].equals(ele)) {
				return true;
			}
		}
		return false;
	}
}
