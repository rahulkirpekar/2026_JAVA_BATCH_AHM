package stringtopic.byimmutable;

public class TestApp5 
{
	public static void main(String[] args) 
	{
		//              0123456
		String value = "Royal Technosoft Private Technosoft Limited";
		
//		System.out.println(value.contains("soft tech"));// true
//		System.out.println(value.indexOf("soft tech"));//-1
//		System.out.println(value.lastIndexOf("Technosoft"));// 25
//		System.out.println(value.startsWith("Royal"));// true
	
		System.out.println(value.endsWith("ted"));// true
	}
}
