package iotopic.byteorientedway.seri;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		// Data
		Student s1= new Student(1, "Rahul", 12, 100);
		
		try
			(
				FileOutputStream fout  = new FileOutputStream("records.txt");
				
				ObjectOutputStream out = new ObjectOutputStream(fout);
				
			)
		{
			out.writeObject(s1);
			
			System.out.println("success");

		}catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
}
