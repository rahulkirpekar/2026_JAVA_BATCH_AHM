package oops.statictopic;

import java.util.Scanner;

public class Student 
{
	int rno;
	String name;
	int std;
	int marks;
	static String schoolName;// Allocate One copy For One class  	
	
	// static method
	static void setSchoolName(String schoolName) 
	{
		Student.schoolName = schoolName;
	}
	public void scanData() 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Rno : ");
		rno = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Name : ");
		name = sc.nextLine();
		System.out.println("Enter Std : ");
		std = sc.nextInt();
		System.out.println("Enter Marks : ");
		marks = sc.nextInt();
	}
	public void dispData() 
	{
		System.out.println(rno+" " + name+" " + std + " " + marks + " " + schoolName);
	}
	
	public static void main(String[] args) 
	{
		Student.setSchoolName("DPS");
		
		Student s1=  new  Student();
		Student s2=  new  Student();
		Student s3=  new  Student();
		
		s1.scanData();
		s2.scanData();
		s3.scanData();
		
		s1.dispData();
		s2.dispData();
		s3.dispData();
	}
}