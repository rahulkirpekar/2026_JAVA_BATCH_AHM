package iotopic.byteorientedway;

import java.io.FileOutputStream;
import java.util.Scanner;

// Byte oriented way ---> string data write and read
public class TestApp1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name : ");
		String name  = sc.nextLine();// ABC

		// string data --convert into byte type data
		byte b[] = name.getBytes();// A-65,B-66,C--67
		
		
		FileOutputStream fout = null;
		try 
		{
			// 1. File Connection
			fout = new FileOutputStream("royal1.txt");
			
			// 2. File Operation(write)
			fout.write(b);
			
			// 3. File Connection Close
			fout.close();
			
			System.out.println("success");
		} catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
}