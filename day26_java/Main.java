package day26_java;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
	public static void main(String[] args) throws IOException {
//		String content="Student exam answers";
//		FileOutputStream fout=new FileOutputStream("answer txt");
//		
//		fout.write(content.getBytes());
//		fout.close();
//		System.out.println("data written Successfull");
//	}
		
		FileInputStream fin=new FileInputStream("answer txt");
		
		int i;
		while((i=fin.read())!=-1) {
			System.out.print((char) i);
		}
		
		fin.close();
			
		}

}
