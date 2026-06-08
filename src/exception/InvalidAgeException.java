package exception;

// Custom Exception / User Defined Exception

// 1. Checked Exception
//public class InvalidAgeException extends Exception


//2. Un-Checked Exception
public class InvalidAgeException extends RuntimeException
{
	public InvalidAgeException(String msg) 
	{
		super(msg);
	}
}
