package stringtopic.byimmutable;

import java.util.Scanner;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name : ");//   01234567890123456789012345678901 
		String name  = sc.nextLine();//			"Royal Technosoft Private Limited";

//		int a[] = new int[5];
//		System.out.println(a.length);
		
//		int length = name.length();
//		System.out.println("String Length : " + length);
		
//		char value = name.charAt(0);
//		System.out.println("value : " + value);
		
		for (int i = 0; i < name.length(); i++) 
		{
			System.out.println("name.charAt("+i+") : " + name.charAt(i));
		}
	}
}
