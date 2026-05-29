package exception;

import java.util.Scanner;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter No1 : ");
		int no1 = sc.nextInt();
		System.out.println("Enter No2 : ");
		int no2 = sc.nextInt();
		
		int ans =  0;
		
		try 
		{
			// raise exception
			ans = no1 / no2;
			
		}
		catch(ArithmeticException e) 
		{
			e.printStackTrace();
			System.out.println("Exception Handled By Catch Block");
		}
		
		System.out.println("Division : " + ans);
	}
}
