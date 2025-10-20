package org.gp;

public class NoOfTimesChar {
public static void main(String[] args) {
	System.out.println("Hi");
	String str="i am in bangalore";
	
	char[] ar=str.toCharArray();
	
	for(int i=0;i<ar.length;i++) {
		int count=0;
		for(int j=0;j>=i;j++) {
			if(ar[i]==ar[j]) {
				count++;
			}
			System.out.println(count);
		}
	}
}
}
