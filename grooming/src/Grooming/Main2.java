package Grooming;

public class Main2 {

	public Main2() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		String str = " k ";
		String[] ar = str.split(" ");
		for (int i = ar.length - 1; i >= 0; i--) {
			System.out.print(ar[i]+" ");
		}
	}
}
