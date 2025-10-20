package Grooming;

import java.util.Arrays;

public class ForUniqueArraySai {
	
	public static void main(String[] args) {
		int[] ar = { 2, 5, 1, 2, 5, 4, 2, 5 };
		Arrays.sort(ar);
		//[1, 2, 2, 2, 4, 5, 5, 5]
		System.out.println(Arrays.toString(ar));
		int j=0;
		int res[]=new int[ar.length];
		for(int i=0;i<ar.length-1;i++)
		{
			if(ar[i]!=ar[i+1])
			{
				res[j++]=ar[i];
			}
		}
		res[j]=ar[ar.length-1];
		
		for(int i=0;i<=j;i++)
		{
			System.out.print(res[i]+" ");
		}
	}

}
