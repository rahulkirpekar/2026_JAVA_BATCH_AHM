package exception.methodovrriding;

import java.io.FileNotFoundException;
import java.io.IOException;

/*
Rules of Exception Handling with Method Overriding
======================================================

There are many rules if we talk about method overriding with exception handling.

Some of the rules are listed below:

1. If the superclass method does not declare an exception
=========================================================
	===>subclass overridden method cannot declare the checked exception 
	but it can declare unchecked exception.


2. If the superclass method declares an exception
=========================================================
	===>subclass overridden method can declare same, 
	
	===>subclass exception or 
	
	===>no exception but 
	
	===>cannot declare parent exception.

*/
public class B extends A
{
	@Override
	public void test1() throws Exception
	{
		
	}
}
