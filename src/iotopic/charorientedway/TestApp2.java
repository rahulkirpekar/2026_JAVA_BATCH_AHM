package iotopic.charorientedway;

import java.io.FileReader;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		// Java7--Auto Closable Resource
		//---------------------------------	
		//Character Orientedway ==>read
		try 
			(
				// File Connection Open	
				FileReader fr = new FileReader("C:\\Users\\Royal\\eclipse-workspace\\2026_JAVA_BATCH_AHM\\royal100.txt");
			)
		{
			int temp;
			
			while( (temp = fr.read()) != -1) 
			{
				System.out.print((char)temp);
			}
			
		} catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
}