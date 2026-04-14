package oops.abstopic.aclass.pack1;

public class B extends A
{
	int no2;
	
	public B() 
	{
		System.out.println("B : Default Constructor");
		no2=2000;
	}
	
	@Override
	public void test1() 
	{
		System.out.println("B--test1()");
	}
	@Override
	public void test2() 
	{
		System.out.println("B--test2()");
	}
	
	public static void main(String[] args) 
	{
		B obj = new B();
//		obj.test1();
//		obj.test2();
//		obj.test3();
//		obj.test4();
	}
}
