package Grooming.pattern;

public class BharathiQsn {
	public static void main(String[] args) {
		int n = 5;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n - i; j++) 
			{
				System.out.print("  ");
			}
			int no=1;
			for (int j = 1; j <= 2 * i - 1; j++) {
				System.out.print(no+" ");
				if(j<i)
					no++;
				else
					no--;
			}
			System.out.println();
		}
		
	}
}
