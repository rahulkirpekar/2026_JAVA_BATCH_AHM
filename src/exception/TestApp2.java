package exception;

import java.util.Scanner;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter No1 : ");
		int no1 = sc.nextInt();
		System.out.println("Enter No2 : ");
		int no2 = sc.nextInt();
		
		int ans = 0;
		
		// try with catch
		// try with Multiple catch block
		
		try 
		{
			// raise Exception
			ans = no1 / no2;
			
			int a[] = new int[5];
			a[4] =10;
			
			String value = null;
			System.out.println(value.length());
			
		}
		catch(ArithmeticException e) 
		{
			System.out.println("Exception Handled By Catch Block");
			e.printStackTrace();
		}
		catch(ArrayIndexOutOfBoundsException e) 
		{
			System.out.println("Exception Handled By Catch Block");
			e.printStackTrace();
		}
		catch(Exception e) 
		{
			System.out.println("===>Exception Handled By Catch Block");
			e.printStackTrace();
		}

		System.out.println("Ans : " + ans);
		
	}
}
