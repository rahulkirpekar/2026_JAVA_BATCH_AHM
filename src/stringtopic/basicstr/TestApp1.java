package stringtopic.basicstr;

import java.io.IOException;
import java.util.Scanner;

public class TestApp1 
{
	public static void main(String[] args) throws IOException
	{
		// How to scan Character inn java
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Character : ");
		char value = (char)System.in.read();// A--65--A
		
//		char value = sc.next().charAt(0);// R
		
		System.out.println("value : " + value);
		
	}
}
