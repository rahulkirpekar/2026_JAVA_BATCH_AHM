package oops.finaltopic.pack1;

public class B 
{
	// Data Members
	final int no;// =100
	
	// Default Constructor
	B()
	{
		no = 1000;
	}
	// Para Constructor
	B(int no)
	{
		this.no = no;
	}
	public static void main(String[] args) 
	{
		B obj = new B(5000);
		
		System.out.println("obj.no : " + obj.no);
	}
}
