package exception;

import java.io.IOException;
import java.util.Scanner;

public class TestApp2 
{
	public static void isValidForVote(int age) throws IOException
	{
		if(age < 18) 
		{
			// raise exception
			throw new IOException("\nInavlid Age,\n\tPlease enter Valid Age.");
		}else 
		{
			System.out.println("Welcom for Vote");
		}
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Age for Vote : ");
		int age = sc.nextInt();
		
		try 
		{
			isValidForVote(age);
			
		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		System.out.println("After Exception ===");
	}
}
