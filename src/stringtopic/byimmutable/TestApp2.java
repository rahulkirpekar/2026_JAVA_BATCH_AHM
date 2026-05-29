package stringtopic.byimmutable;

import java.util.Scanner;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name : ");
		String name  = sc.nextLine();	

		for(int i = name.length()-1; i >= 0; i--) 
		{
			System.out.println("name.charAt("+i+") : " + name.charAt(i));
		}
	}
}
