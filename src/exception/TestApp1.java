package exception;

import java.io.IOError;
import java.io.IOException;
import java.util.Scanner;

public class TestApp1 
{
	public static void main(String[] args) throws IOException
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter No1 : ");
		int no1 = sc.nextInt();
		System.out.println("Enter No2 : ");
		int no2 = sc.nextInt();
		
		int ans;
		
		try 
		{
			ans  = no1/no2;
			
		}catch(Exception e) 
		{
			ans = 0;
			e.printStackTrace();
			
			System.out.println("Exception handled by catch Block");
		}finally 
		{
			System.out.println("Finally Block");
		}
		
		System.out.println("Addition : "  + ans);
	}
}
