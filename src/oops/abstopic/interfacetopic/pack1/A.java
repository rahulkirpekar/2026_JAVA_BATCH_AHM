package oops.abstopic.interfacetopic.pack1;

// interface---100% Abstraction 
public interface A 
{
//	1. Constant Variables(Dm's---public static final)
	
	int NO1 = 10; // public static final 
	static final int NO2 = 20;// public 
	public final int NO3 = 30;// static  
	public static int NO4 = 40;// final  
	public final static int NO5 = 50; 
	
//	2. Method
//	1. Abstract Method--[public abstract]
	public abstract void test1();// public abstract  
	void test2();// public abstract  
	public void test3();// abstract  
	abstract void test4();// public
		
//	2. Non-Abstract Method 
//		1. static method----Java-8
	public static void testStatic() 
	{
		System.out.println("testStatic : static method");
	}
	
//		2. default method---Java-8
	public default void testDefault() 
	{
		System.out.println("testDefault : default method");
		testPrivate();
	}
	
//		3. private method---Java-9
	private void testPrivate() 
	{
		System.out.println("testPrivate : private method");
	}
}
