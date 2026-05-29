package stringtopic.byimmutable;

public class TestApp6 
{
	public static void main(String[] args) 
	{
//		String value = "royal";
//		System.out.println("value.toUpperCase() : " +value.toUpperCase());
//		
//		value = "RAKESH";
//		System.out.println("value.toLowerCase() : "  + value.toLowerCase());
		
//		String value = " royal tech ";
//		System.out.println("value.length() : " +value.length());
		
//		value = value.trim();
//		System.out.println("value.length() : " +value.length());
		
//		String value = "royal technosoft private limited";
		
//		System.out.println(value.indexOf("private"));
//		System.out.println(value.substring(17,24));

		String value = "royal technosoft private limited";
		String a[] = value.split("\\s");
	
		System.out.println("Words count : " + a.length);
		
		for (int i = 0; i < a.length; i++) 
		{
			System.out.println("a["+i+"] : " + a[i]);
		}
	}
}
