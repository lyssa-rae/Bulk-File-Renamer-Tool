/*
 *  Project: Bulk File Renamer Tool
 *  Author: Andrew Guy
 *  Date: Dec 2, 2026
 *  Description: Handles selecting folders, retrieving files, and managing the file list.
 */

package bulkfilerenamer;

import java.io.File;
import java.io.IOException;

public class FileManager {
    
    // attributes
    String folderPath;
    File folder;
    File[] files;
    
 // constructor method
    public FileManager() {
        folderPath = "";
        folder = new File(folderPath);
        files = folder.listFiles();
    } // end constructor
    
    // constructor method
    public FileManager(String folderPath, File folder, File[] files) {
        this.folderPath = folderPath;
        this.folder = folder;
        this.files = files;
    } // end constructor
    
    // sets the folder path
    public void setFolderPath(String folderPath) {
        this.folderPath = folderPath;
    } // end set
 
    // sets this folder
    public void setFolder(File folder) {
        this.folder = folder;
    } // end set
    
    // sets files
    public void setFiles (File[] files) {
        this.files = files;
    } // end set
    
    // gets the folder path
    public String getFolderPath() {
        return folderPath;
    } // end get
    
    // gets this folder
    public File getFolder() {
        return folder;
    } // end get
    
    // gets the files
    public File[] getFiles() {
        return files;
    } // end get

} // end class
