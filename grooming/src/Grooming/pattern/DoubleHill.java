package Grooming.pattern;

public class DoubleHill {
	public static void main(String[] args) {
		int n = 5;
		for (int i = 1; i <= n; i++) {
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			
			for (int j = 1; j <= n; j++) {
				if(j<=i)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			
			for(int k=1;k<=i;k++) {
				System.out.print("* ");
			}
			
			System.out.println();
		}
		
	}
}
