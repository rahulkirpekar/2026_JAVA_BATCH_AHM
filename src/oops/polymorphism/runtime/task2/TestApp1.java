package oops.polymorphism.runtime.task2;

import java.util.Scanner;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter below choice:  ");
		System.out.println("1) For AxisBank ");
		System.out.println("2) For SbiBank ");
		System.out.println("3) For KotakBank ");
		int choice = sc.nextInt();

		RbiBank bank = null;
		switch(choice) 
		{
			case 1: bank = new AxisBank();
					System.out.println("Axis Bank ROI : " + bank.getRoi()+"%.");	
					
					break;
	
			case 2: bank = new SbiBank();
					System.out.println("SBI Bank ROI : " + bank.getRoi()+"%.");	
					break;
	
			case 3: bank = new KotakBank();
					System.out.println("Kotak Bank ROI : " + bank.getRoi()+"%.");	
					break;
		}
	}
}



