package exception;

import java.util.Scanner;

public class TestApp5 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter No1 : ");
		int no1 = sc.nextInt();
		System.out.println("Enter No2 : ");
		int no2 = sc.nextInt();
		
		int ans = 0;
		
		// Nested try..catch Block
		try 
		{
			ans = no1 / no2;
		} 
		catch (NullPointerException e) 
		{
			e.printStackTrace();
		}
		finally 
		{
			System.out.println("I am Finally Block");	
		}
		System.out.println("====General Statements===");
	}

}
