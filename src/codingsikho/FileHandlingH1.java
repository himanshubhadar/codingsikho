package codingsikho;

import java.io.*;


public class FileHandlingH1 {

	public static void main(String[] args) throws IOException {
       
		File f1 =new File("create.text");
		/*
		 * System.out.println(f1.exists()); System.out.println(f1.canWrite());
		 * System.out.println(f1.length()); System.out.println(f1.getName());
		 */
		
		
		
		
		f1.createNewFile();
		
		System.out.println(f1.exists());
		System.out.println(f1.canWrite());
		System.out.println(f1.length());
		System.out.println(f1.getName());
    
	}

}
