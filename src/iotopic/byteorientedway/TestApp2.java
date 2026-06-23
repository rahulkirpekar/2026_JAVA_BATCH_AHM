package iotopic.byteorientedway;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		String value="";
		FileInputStream fin = null;
		
		try 
		{
			// 1. File Connection Open
			fin = new FileInputStream("C:\\Users\\Royal\\eclipse-workspace\\2026_JAVA_BATCH_AHM\\royal1.txt");
			
			// 2. File Operation(read) 
			int temp;
			
			while(	(temp = fin.read())   != -1 )		 
			{
				value = value.concat((char)temp+"");
			}
			// 3. file connecton close
			fin.close();
		
		} catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		} catch (IOException e) 
		{
			e.printStackTrace();
		}
		System.out.print("Final String : " + value);
	}
}
