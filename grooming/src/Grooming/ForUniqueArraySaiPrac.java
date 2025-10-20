package Grooming;

import java.util.Arrays;

public class ForUniqueArraySaiPrac {
public static void main(String[] args) {
	int[] ar = { 2, 5, 1, 2, 5, 4, 2, 5 };
	Arrays.sort(ar);
	//[1, 2, 2, 2, 4, 5, 5, 5,8]
	System.out.println(Arrays.toString(ar));
	
	int[] temp=new int[ar.length];int k=0;
	for(int i=0;i<ar.length-1;i++) {
		if(ar[i]!=ar[i+1]) {
			temp[k++]=ar[i];
		}
		
	}
	temp[k]=ar[ar.length-1];
	
	System.out.println(Arrays.toString(temp));
}
}
