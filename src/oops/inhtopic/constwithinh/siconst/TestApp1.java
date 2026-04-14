package oops.inhtopic.constwithinh.siconst;

public class TestApp1 
{
	TestApp1()
	{
		System.out.println("TestApp : Default Constructor"); 
	}
	public static void main(String[] args) 
	{
		System.out.println("=====START : Main Method=====");

		B obj = new B(100,200);

		System.out.println("No1 : " + obj.no1);
		System.out.println("No2 : " + obj.no2);
		
		
		System.out.println("=====EXIT : Main Method=====");
	}
}
