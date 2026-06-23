package iotopic.byteorientedway;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		FileInputStream fin = null;
		FileOutputStream fout = null;
		try 
		{
			fin = new FileInputStream("C:\\Users\\Royal\\eclipse-workspace\\2026_JAVA_BATCH_AHM\\src\\iotopic\\byteorientedway\\TestApp1.java");
		
			fout= new FileOutputStream("C:\\Users\\Royal\\eclipse-workspace\\2026_JAVA_BATCH_AHM\\src\\iotopic\\byteorientedway\\CloneTestApp1.java");
			
			int temp;
			
			while(	(temp = fin.read()) != -1) 
			{
				System.out.print((char)temp);
				
				fout.write(temp);
			}
			fin.close();
			fout.close();
		} catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		} catch (IOException e) 
		{
			e.printStackTrace();
		}
	}
}
