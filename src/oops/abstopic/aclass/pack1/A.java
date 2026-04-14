package oops.abstopic.aclass.pack1;

// 50% Abstraction
public abstract	class A 
{
	int no;
	
	public A()
	{
		System.out.println("A : Default Constructor");
		no = 1000;
	}
	
	public abstract void test1();
	public abstract void test2();
	
	public void test3() 
	{
		System.out.println("A--test3()");
	}
	public void test4() 
	{
		System.out.println("A--test4()");
	}
}
