package org.file_handling;

import java.io.File;
import java.io.FileNotFoundException;

public class Nandini_doubt {

	public static void main(String[] args) throws FileNotFoundException {

		File file = new File("");
		file.createNewFile();
		System.out.println("file is created");

	}

}
