package file_handling_programs;

import java.io.File;

public class O2_MakingTextFile {

	public static void main(String[] args) 
	{
		 try
		   {
			 
			   File f = new File("D:\\selenium_files\\java_programs\\Core_Java_trianing\\my_java_notes\\mynnotes.txt");
			   
			   if(f.exists())
			   {
				   System.out.println("Text file already present");
			   }
			   else
			   {
				   f.createNewFile();
				   System.out.println("File created successfully.");
			   }
			  
		   }
		   catch(Exception ex)
		   {
			   ex.printStackTrace();
		   }
	}

}
