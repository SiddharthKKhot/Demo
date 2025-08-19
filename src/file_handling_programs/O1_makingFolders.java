package file_handling_programs;

import java.io.File;

public class O1_makingFolders {

	public static void main(String[] args) 
	{
		 try
		   {
			 
			   File f = new File("C:\\Games\\my_games");
			   
			   if(f.exists())
			   {
				   System.out.println("Folder already present");
			   }
			   else
			   {
				   f.mkdir();
				   System.out.println("Folder created successfully.");
			   }
			  
		   }
		   catch(Exception ex)
		   {
			   ex.printStackTrace();
		   }
	}
}
