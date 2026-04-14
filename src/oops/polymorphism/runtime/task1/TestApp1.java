package oops.polymorphism.runtime.task1;

import java.util.Scanner;

public class TestApp1 
{
	public static void getPlacedByBehaviour(Person person) 
	{
		// Runtime Polymorphism
		person.getBehave();
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter below choice : ");
		
		System.out.println("1) For School");
		System.out.println("2) For Org");
		System.out.println("3) For PublicPlace");
		System.out.println("4) For Home");
		int choice= sc.nextInt();
		
		Person person = null;
		
		switch (choice) 
		{
			case 1: person = new School();
					getPlacedByBehaviour(person);
					break;

			case 2: person = new Org();
					getPlacedByBehaviour(person);
					break;

			case 3: person = new PublicPlace();
					getPlacedByBehaviour(person);
					break;

			case 4: person = new Home();
					getPlacedByBehaviour(person);
					break;
		}
	}
}