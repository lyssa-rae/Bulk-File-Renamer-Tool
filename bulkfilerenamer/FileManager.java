/*
 *  Project: Bulk File Renamer Tool
 *  Author: Andrew Guy
 *  Date: Dec 16, 2026
 *  Description: Handles selecting folders, retrieving files, and managing the file list.
 */

package bulkfilerenamer;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    
    // attributes
    private String folderPath;
    private File folder;
    private final ArrayList<File> selectedFiles;

    
    // constructor method
    public FileManager() {
        this.folderPath = "";
        this.folder = null;
        this.selectedFiles = new ArrayList<>();
    } // end constructor
    
    // loads a list of individually chosen files
    public void setSelectedFiles(List<File> files) {
        selectedFiles.clear();
        if (files != null && !files.isEmpty()) {
            for (File file : files) {
                if (file != null && file.isFile()) {
                    selectedFiles.add(file);
                } // end if
            } // end for
            if (!selectedFiles.isEmpty()) {
                this.folder = selectedFiles.get(0).getParentFile();
                this.folderPath = (this.folder != null) ? this.folder.getAbsolutePath() : "";
            } // end if
        } // end if
    } // end method
    
    // loads all files directly inside a chosen directory
    /*public void loadFilesFromFolder(File directory) {
        selectedFiles.clear();
        if (directory != null && directory.isDirectory()) {
            this.folder = directory;
            this.folderPath = directory.getAbsolutePath();
            File[] folderFiles = directory.listFiles();
            if (folderFiles != null) {
                for (File file : folderFiles) {
                    if (file.isFile()) {
                        selectedFiles.add(file);
                    } // end if
                } // end for
            } // end if
        } // end if
    } // end method
    */
    
    // checks if there are files selected
    public boolean hasFiles() {
        return !selectedFiles.isEmpty();
    }
    
    // clears list of Files
    public void clearFiles() {
        selectedFiles.clear();
        folder = null;
        folderPath = "";
    } // end method
    
    // sets the folder path
    public void setFolderPath(String folderPath) {
        this.folderPath = folderPath;
    } // end set
 
    // sets this folder
    public void setFolder(File folder) {
        this.folder = folder;
    } // end set
    
    // gets the folder path
    public String getFolderPath() {
        return folderPath;
    } // end get
    
    // gets this folder
    public File getFolder() {
        return folder;
    } // end get
    
    // get file count
    public int getFileCount() {
        return selectedFiles.size();
    } // end get
     
    // gets the files
    public ArrayList<File> getSelectedFiles() {
        return selectedFiles;
    } // end get

} // end class
