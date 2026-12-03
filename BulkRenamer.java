
/*
 * Project: Bulk File Renamer Tool
 * Author: Alyssa Fifer
 * Date: December 3, 2026
 * Description: Handles renaming selected files based on new filenames.
 */

package bulkfilerenamer;

import java.io.File;
import java.util.ArrayList;

public class BulkRenamer {

    // Stores the files selected for renaming.
    private ArrayList<File> filesToRename;

    // Stores the proposed new filenames.
    private ArrayList<String> newFileNames;

    // Tracks whether the renaming operation was successful.
    private boolean renameSuccessful;


    // Creates a BulkRenamer object with empty lists.
    public BulkRenamer() {
        filesToRename = new ArrayList<>();
        newFileNames = new ArrayList<>();
        renameSuccessful = false;
    }


    // Creates a BulkRenamer object with the specified files and new filenames.
    public BulkRenamer(ArrayList<File> filesToRename, ArrayList<String> newFileNames) {
        this.filesToRename = filesToRename;
        this.newFileNames = newFileNames;
        renameSuccessful = false;
    }


    // Returns the list of files selected for renaming.
    public ArrayList<File> getFilesToRename() {
        return filesToRename;
    }


    // Sets the list of files selected for renaming.
    public void setFilesToRename(ArrayList<File> filesToRename) {
        this.filesToRename = filesToRename;
    }


    // Returns the list of proposed new filenames.
    public ArrayList<String> getNewFileNames() {
        return newFileNames;
    }


    // Sets the list of proposed new filenames.
    public void setNewFileNames(ArrayList<String> newFileNames) {
        this.newFileNames = newFileNames;
    }


    // Returns whether the renaming operation was successful.
    public boolean isRenameSuccessful() {
        return renameSuccessful;
    }


    // Sets the status of the renaming operation.
    public void setRenameSuccessful(boolean renameSuccessful) {
        this.renameSuccessful = renameSuccessful;
    }

}
