//Jamian Cardona
//CSCI211 Computer Programming & Design

package final_project;

//******************** IMPORT FILE I/O LIBRARIES ********************

//--------------- FILE WRITING ----------------

import java.io.File;
import java.io.PrintWriter;

//--------------- FILE READING/ERROR CATCHING ---------------

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class FileIO
{
	//***************************************************************
	//******************** OVERWRITE FILE METHOD ********************
	//***************************************************************

	public static String overwriteFile(String data, String fileName) 	//Creates a file or overwrites it if it exists.
	{
		//******************** DECLARE VARIABLES/OBJECTS ********************
		
		String feedback; 					//Feedback
		File file = new File(fileName); 	//File
		
		//******************** WRITE TO FILE ********************
		
		try(PrintWriter output = new java.io.PrintWriter(new java.io.FileOutputStream(file))) 	//Create printwriter and try to...
		{
			output.println(data); 	//print the string of data to new the file.
			feedback = "SUCCESS";	//Set the feedback string to "SUCCESS."
		}
		catch(IOException err) 	//If an I/O exception error is caught,...
		{
			feedback = "ERROR: " + err.getMessage(); 	//display the error message in feedback.
		}
		
		return feedback; 	//Return feedback.
	}
	
	//***************************************************************
	//******************** APPEND TO FILE METHOD ********************
	//***************************************************************
	
	public static String appendToFile(String data, String fileName) 	//Creates a file or appends to it if it exists.
	{
		//******************** DECLARE VARIABLES/OBJECTS ********************
	
		String feedback;					//Feedback
		File file = new File(fileName); 	//File
		
		//******************** WRITE TO FILE ********************
		
		try(PrintWriter output = new java.io.PrintWriter(new java.io.FileOutputStream(file, true))) 	//Create printwriter and try to...
		{
			output.println(data); 	//print the string of data to existing file.
			feedback = "SUCCESS";	//Set the feedback string to "SUCCESS."
		}
		catch(IOException err) 	//If an I/O exception error is caught,...
		{
			feedback = "ERROR: " + err.getMessage(); 	//display the error message in feedback.
		}
		
		return feedback; 	//Return feedback.
	}
	
	//**********************************************************************
	//******************** COUNT NUMBER OF LINES METHOD ********************
	//**********************************************************************
	
	public static int countAllLinesOfData(String fileName) 	//Counts the number of lines in a text file.
	{
	
		int numLines = 0; 	//Initialize int variable for number of lines.
		
		try(BufferedReader br = new BufferedReader(new FileReader(fileName))) 	//Try to create a buffered reader.
		{
			while(br.readLine() != null) 	//While the current line isn't empty,...
			{
				numLines++; 	//increment numLines.
			}
		}
		catch(IOException err) 	//If an I/O exception error is caught,...
		{
			
		}
		
		return numLines; 	//Return numLines.
	}
	
	//******************************************************************
	//******************** GET ARRAY OF DATA METHOD ********************
	//******************************************************************
	
	public static String[] getArrayOfData(String fileName) 	//Gets an array of strings from a text file.
	{
		//******************** DECLARE VARIABLES ********************
	
		String line;									//Line of Data
		int numLines = countAllLinesOfData(fileName); 	//Number of Lines
		String[] allLines = new String[numLines];		//All Lines of Data (Array)
		int ctr = 0;									//Counter
		
		try(BufferedReader br = new BufferedReader(new FileReader(fileName))) 	//Try to create a buffered reader.
		{
			while((line = br.readLine()) != null) 	//While the line of data is not null,...
			{
				allLines[ctr] = line; 	//store the line of data into the array of data.
				ctr++;					//Increment ctr.
			}
		}
		catch(IOException err) 	//If an exception error is caught,...
		{
			return null; 	//return null.
		}
		
		return allLines; 	//Return allLines.
	}
}