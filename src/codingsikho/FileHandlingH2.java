package codingsikho;

import java.io.*;

public class FileHandlingH2 { 


	
	public static void main(String[] args) throws IOException {
	       
		//File f1 =new File("create.text");
		String s1 = "HimanshuWedsRekha at 21 April";
		FileOutputStream f2 =new FileOutputStream("create.text",true);   // if true will not here it eill be remove
		char c1[] = s1.toCharArray();
		char i;
	    for(i=0;i<c1.length;i++)
	    {
	    	f2.write(c1[i]);
	    }
		f2.close();
		
	}


}
