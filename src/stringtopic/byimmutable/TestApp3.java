package stringtopic.byimmutable;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		// isEmpty
		// isBlank
		
		String name1 = "royal";
		String name2 = " ";
		
		System.out.println(name1.isEmpty());// false
		System.out.println(name1.isBlank());// false

		System.out.println("-------------------------------------");
		
		System.out.println(name2.isEmpty());// false
		System.out.println(name2.isBlank());// true		
	}
}
