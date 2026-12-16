//Jamian Cardona
//CSCI211 Computer Programming & Design

package final_project;

public class Validation
{
	public static boolean isValidInteger(String strNum)
	{
		try 	//Try to execute the following code block....
		{
			Integer.parseInt(strNum); 	//Parse the received string into an integer....
		}
		catch(NumberFormatException e) 	//Catch a number formatting error and execute the following code block....
		{
			return false; 	//Return false (exit method).
		}
		
		return true; 	//Return true.
	}
	
	public static boolean isValidFloat(String strNum)
	{
		try 	//Try to execute the following code block....
		{
			Float.parseFloat(strNum); 	//Parse the received string into a float....
		}
		catch(NumberFormatException e) 	//Catch a number formatting error and execute the following code block....
		{
			return false; 	//Return false (exit method).
		}
		
		return true; 	//Return true.
	}
	
	public static boolean isValidDouble(String strNum)
	{
		try 	//Try to execute the following code block....
		{
			Double.parseDouble(strNum); 	//Parse the received string into a double....
		}
		catch(NumberFormatException e) 	//Catch a number formatting error and execute the following code block....
		{
			return false; 	//Return false (exit method).
		}
		
		return true; 	//Return true.
	}
	
	public static boolean isExactLength(String input, int len)
	{
		return input.length() == len; 	//Return if input length is equal to len (true or false).
	}
	
	public static boolean isLengthBetween(String input, int min, int max)
	{
		int strLen = input.length();			//Store the length of input in strLen.
		return strLen >= min && strLen <= max; 	//Return if strLen is between min and max inclusive (true or false).
	}
	
	public static boolean isIntBetween(int num, int min, int max)
	{
		return min <= num && num <= max;
	}
	
	public static boolean isDoubleBetween(double num, double min, double max)
	{
		return min <= num && num <= max;
	}
	
	public static boolean isAllDigits(String input)
	{
		if(input.isEmpty())
		{
			return false;
		}
		
		for(char strChar: input.toCharArray()) 	//Loop for each character inside of input....
		{
			if(!Character.isDigit(strChar)) 	//If the character is not a digit,...
			{
				return false; 	//return false (exit method).
			}
		}
		
		return true; 	//Return true.
	}
	
	public static boolean isAllLetters(String input)
	{
		if(input.isEmpty())
		{
			return false;
		}
		
		for(char strChar: input.toCharArray()) 	//Loop for each character inside of input....
		{
			if(!Character.isLetter(strChar)) 	//If the character is not a letter,...
			{
				return false; 	//return false (exit method).
			}
		}
		
		return true; 	//Return true.
	}
	
	public static boolean isAlphanumeric(String input)
	{
		if(input.isEmpty())
		{
			return false;
		}
		
		for(char strChar : input.toCharArray())
		{
			boolean isLetter = (strChar >= 'A' && strChar <= 'Z') || (strChar >= 'a' && strChar <= 'z');
			boolean isDigit = strChar >= '0' && strChar <= '9';
			
			if(!isLetter && !isDigit)
			{
				return false;
			}
		}
		
		return true;
	}
	
	public static final String[] badWords = {"fuck", "shit", "piss", "ass", "damn", "bitch", "bastard", "dick"};
	
	public static boolean gotBadWord(String input)
	{
		String words[] = input.toLowerCase().split("[^a-z0-9]+");
		
		for(String word : words)
		{
			for(String badWord : badWords)
			{
				if(word.equals(badWord))
				{
					return true;
				}
			}
		}
		
		return false;
	}
	
	public static boolean isOneOf(int choice, Integer[] options)
	{
		for(int option : options)
		{
			if(choice == option)
			{
				return true;
			}
		}
		
		return false;
	}
}