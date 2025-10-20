package org.Imp;

public class Main {
	public static void main(String[] args) {
		System.out.println("Hello world");

		String str = "12pradeep18yadav10k";
		String temp = "";
		int total = 0;
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			if (c >= '0' && c <= '9') {
				temp = temp + c;
			}
			else 
			{
				if (!temp.equals("")) {
					total = total + Integer.parseInt(temp);
					temp = "";
				}
			}
		}
		System.out.println(total);

	}

}
