package Grooming.pattern;

public class P1 {
public static void main(String[] args) {
	int n=5;
	for(int i=1;i<=n;i++) {
		for(int j=1;j<=n-i;j++) {
			System.out.print(" ");
		}
		int x=n;
		for(int j=1;j<=i;j++) {
			System.out.print(x--);
		}
		System.out.println();
	}
}
}
