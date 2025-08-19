package file_handling_programs;

import java.io.File;

public class O4_DeleteFolder {

	public static void main(String[] args) 
	{
		 try
		   {
			 
			   File f = new File("C:\\Games\\my_games");
			   
			   if(f.exists())
			   {
				   f.delete();
				   System.out.println("Folder successfully deleted");
			   }
			   else
			   {
				   System.out.println("Folder doent exists");
			   }
			  
		   }
		   catch(Exception ex)
		   {
			   ex.printStackTrace();
		   }
	}
}
