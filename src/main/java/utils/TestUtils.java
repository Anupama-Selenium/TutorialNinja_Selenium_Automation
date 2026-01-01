package utils;

import java.util.Date;

public class TestUtils {

	public static String generateEmail()
	{
	 return generateDate()+System.currentTimeMillis()+"@gmail.com";
	}
	
	public static String generateDate()
	{
		
		return new Date().toString().replaceAll("\\s", "_").replaceAll("\\:", "");
		 
	}
}
