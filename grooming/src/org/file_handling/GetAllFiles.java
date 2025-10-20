package org.file_handling;

import java.io.File;

public class GetAllFiles {
	public static void main(String[] args) {
//	File f=new File("C:\Users\DELL\Downloads");
		File f = new File("C:\\Users\\DELL\\Desktop");

		File[] far = f.listFiles();

		for (int i = 0; i < far.length; i++) {
			System.out.println(far[i].getName());
		}
	}
}
