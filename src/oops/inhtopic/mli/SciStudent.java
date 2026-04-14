package oops.inhtopic.mli;

import java.util.Scanner;

// MultiLevel Inheritance
public class SciStudent extends Student
{
	String subject;
	
	public void scanData() 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Rno : ");
		rno = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter  Name : ");
		name = sc.nextLine();
		System.out.println("Enter Std : ");
		std = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Subject : ");
		subject = sc.nextLine();
		System.out.println("Enter Marks : ");
		marks = sc.nextInt();
	}
	public void dispData() 
	{
		System.out.println(rno+" " + name+" " + std + " " + subject+" "+marks);
	}
	
	public static void main(String[] args) 
	{
		SciStudent s1 = new SciStudent();
		
		s1.scanData();
		s1.dispData();
	}
}
