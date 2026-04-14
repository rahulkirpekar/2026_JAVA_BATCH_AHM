package oops.accessmodifiers.pack1;

import java.util.Scanner;

public class Student 
{
	public int rno;
	public String name;
	public int std;
	public int marks;
	
	
	public void scanData() 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Rno : " );
		rno = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Name : " );
		name = sc.nextLine();
		System.out.println("Enter Std : " );
		std = sc.nextInt();
		System.out.println("Enter Marks : " );
		marks = sc.nextInt();
	}
	
}
