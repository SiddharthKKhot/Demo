package file_handling_programs;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class O3_writing_inTextFile {

    public static void main(String[] args) {
        String notes = "\nTopic : delete folder , subfolder and files. \n ************************************************\n\n"
        		+ "package file_handling_programs;\r\n"
        		+ "\r\n"
        		+ "import java.io.File;\r\n"
        		+ "\r\n"
        		+ "public class O5_DeleteFolder_subfolder_and_files {\r\n"
        		+ "\r\n"
        		+ "\r\n"
        		+ "	    public static void main(String[] args) {\r\n"
        		+ "	        try {\r\n"
        		+ "	            File folder = new File(\"C:\\\\Games\\\\my_games\");\r\n"
        		+ "\r\n"
        		+ "	            if (folder.exists()) {\r\n"
        		+ "	                deleteFolder(folder);\r\n"
        		+ "	                System.out.println(\"Folder successfully deleted.\");\r\n"
        		+ "	            } else {\r\n"
        		+ "	                System.out.println(\"Folder doesn't exist.\");\r\n"
        		+ "	            }\r\n"
        		+ "\r\n"
        		+ "	        } catch (Exception ex) {\r\n"
        		+ "	            ex.printStackTrace();\r\n"
        		+ "	        }\r\n"
        		+ "	    }\r\n"
        		+ "\r\n"
        		+ "	    // Recursive method to delete folder contents\r\n"
        		+ "	    public static void deleteFolder(File folder) {\r\n"
        		+ "	        File[] files = folder.listFiles();\r\n"
        		+ "	        if (files != null) {\r\n"
        		+ "	            for (File f : files) {\r\n"
        		+ "	                if (f.isDirectory()) {\r\n"
        		+ "	                    deleteFolder(f);  // recursively delete subfolders\r\n"
        		+ "	                } else {\r\n"
        		+ "	                    f.delete();       // delete files\r\n"
        		+ "	                }\r\n"
        		+ "	            }\r\n"
        		+ "	        }\r\n"
        		+ "	        folder.delete();  // finally delete the empty folder\r\n"
        		+ "	    }\r\n"
        		+ "	}";
        	
        File f = new File("D:\\selenium_files\\java_programs\\Core_Java_trianing\\my_java_notes\\mynnotes.txt");

        FileWriter fw = null;

        try {
            // Check if file exists
            if (f.exists()) {
                System.out.println("Text file already present");
            } else {
                f.createNewFile();
                System.out.println("File created successfully.");
            }

            // Open FileWriter in append mode
            fw = new FileWriter(f, true);
            fw.write(notes);

        } catch (IOException ex) {
            ex.printStackTrace();

        } finally {
            try {
                if (fw != null) {
                    fw.close();  // Important: Always close in finally
                }
            } catch (IOException closeEx) {
                closeEx.printStackTrace();
            }
        }
    }
}
