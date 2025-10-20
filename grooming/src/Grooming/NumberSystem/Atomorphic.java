package Grooming.NumberSystem;

public class Atomorphic {
	public static void main(String[] args) {
		int n = 5;
		int sq = n * n;// 625

		while (n % 10 == sq % 10) {

			n = n / 10;
			sq = sq / 10;
		}
		if (n <= 0) {
			System.out.println("Atomorphic");
		} else {
			System.out.println("not Atomorphic");
		}

	}
}
