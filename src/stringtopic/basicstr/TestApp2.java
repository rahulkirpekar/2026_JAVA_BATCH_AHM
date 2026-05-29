package stringtopic.basicstr;

import java.util.Scanner;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		// 1. next() -- Single word
		// 2. nextLine() -- Multiple words
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name : ");
		String name = sc.nextLine();
//		String name = sc.next();
		
		System.out.println("Name : " + name);
	}
}
