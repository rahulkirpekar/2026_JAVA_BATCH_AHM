package iotopic.byteorientedway.seri;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		Student s[] = new Student[5];
		// Data
		s[0]= new Student(1, "Rahul", 12, 100);
		s[1]= new Student(2, "Ankur", 10, 90);
		s[2]= new Student(3, "Sagar", 12, 80);
		s[3]= new Student(4, "Kunal", 11, 70);
		s[4]= new Student(5, "Shivu", 10, 85);
		
		try
			(
				FileOutputStream fout  = new FileOutputStream("records.txt");
				
				ObjectOutputStream out = new ObjectOutputStream(fout);
			)
		{
			out.writeObject(s);
			
			System.out.println("success");

		}catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
}
