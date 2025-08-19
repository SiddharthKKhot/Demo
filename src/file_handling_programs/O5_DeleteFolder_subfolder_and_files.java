package file_handling_programs;

import java.io.File;

public class O5_DeleteFolder_subfolder_and_files {


	    public static void main(String[] args) {
	        try {
	            File folder = new File("C:\\Games\\my_games");

	            if (folder.exists()) {
	                deleteFolder(folder);
	                System.out.println("Folder successfully deleted.");
	            } else {
	                System.out.println("Folder doesn't exist.");
	            }

	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    }

	    // Recursive method to delete folder contents
	    public static void deleteFolder(File folder) {
	        File[] files = folder.listFiles();
	        if (files != null) {
	            for (File f : files) {
	                if (f.isDirectory()) {
	                    deleteFolder(f);  // recursively delete subfolders
	                } else {
	                    f.delete();       // delete files
	                }
	            }
	        }
	        folder.delete();  // finally delete the empty folder
	    }
	}