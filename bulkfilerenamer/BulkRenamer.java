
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

    // Attributes --------------------------------------------------------------------------------

    // Stores the files selected for renaming.
    private ArrayList<File> filesToRename;

    // Stores the proposed new filenames.
    private ArrayList<String> newFileNames;

    // Tracks whether the renaming operation was successful.
    private boolean renameSuccessful;

    // Tracks the number of successfully renamed files.
    private int successfulRenames;

    // Tracks the number of files that failed to rename.
    private int failedRenames;

    // Stores the names of files that could not be renamed.
    private ArrayList<String> failedFileNames;

    // Stores an error message if the renaming operation cannot start.
    private String errorMessage;

    // Constructors ----------------------------------------------------------------------------

    // Creates a BulkRenamer object with empty lists.
    public BulkRenamer() {
        filesToRename = new ArrayList<>();
        newFileNames = new ArrayList<>();
        renameSuccessful = false;
        failedRenames = 0;
        successfulRenames = 0;
        failedFileNames = new ArrayList<>();
        errorMessage = "";
    }

    // Creates a BulkRenamer object with the specified files and new filenames.
    public BulkRenamer(ArrayList<File> filesToRename, ArrayList<String> newFileNames) {
        this.filesToRename = filesToRename;
        this.newFileNames = newFileNames;
        renameSuccessful = false;
        failedRenames = 0;
        successfulRenames = 0;
        failedFileNames = new ArrayList<>();
        errorMessage = "";
    }

    //Operations -----------------------------------------------------------------------------

    // Renames the selected files using the proposed new filenames.
    public void renameFiles() {

        successfulRenames = 0;
        failedRenames = 0;
        renameSuccessful = false;
        failedFileNames.clear();
        errorMessage = "";

        // Checks whether the file list exists.
        if (filesToRename == null) {
            errorMessage = "The file list is missing.";
            return;
        }

        // Checks whether the new filename list exists.
        if (newFileNames == null) {
            errorMessage = "The new filename list is missing.";
            return;
        }

        // Checks whether both lists contain the same number of entries.
        if (filesToRename.size() != newFileNames.size()) {
            errorMessage = "The number of files and new filenames does not match.";
            return;
        }

        // Checks whether any files were selected.
        if (filesToRename.isEmpty()) {
            errorMessage = "No files were selected.";
            return;
        }


        // Goes through each file in the list.
        for (int i = 0; i < filesToRename.size(); i++) {

            // Gets the current file and its proposed new filename.
            File currentFile = filesToRename.get(i);
            String newFileName = newFileNames.get(i);

            // Checks whether the file and new filename are valid.
            if (currentFile == null || !currentFile.isFile() ||
                    newFileName == null || newFileName.trim().isEmpty() ||
                    newFileName.contains("/") || newFileName.contains("\\") ||
                    newFileName.equals(".") || newFileName.equals("..")) {

                failedRenames++;

                if (currentFile != null) {
                    failedFileNames.add(currentFile.getName());
                } else {
                    failedFileNames.add("Unknown file");
                }

                continue;
            }

            // Gets the folder containing the original file.
            File parentFolder = currentFile.getParentFile();

            // Makes sure the parent folder exists.
            if (parentFolder == null) {
                failedRenames++;
                failedFileNames.add(currentFile.getName());
                continue;
            }

            // Creates a File object for the proposed new filename.
            File renamedFile = new File(parentFolder, newFileName);

            // Checks whether another file already has that name.
            if (renamedFile.exists() && !renamedFile.equals(currentFile)) {
                failedRenames++;
                failedFileNames.add(currentFile.getName());
                continue;
            }

            // Attempts to rename the file.
            if (currentFile.renameTo(renamedFile)) {

                // Records a successful rename.
                successfulRenames++;

                // Updates the file list with the new file reference.
                filesToRename.set(i, renamedFile);

            } else {

                // Records a failed rename.
                failedRenames++;
                failedFileNames.add(currentFile.getName());
            }
        }

        // Determines whether every file was renamed successfully.
        renameSuccessful = failedRenames == 0;
    }

    // Setters --------------------------------------------------------------------------------------------

    // Sets the list of files selected for renaming.
    public void setFilesToRename(ArrayList<File> filesToRename) {
        this.filesToRename = filesToRename;
    }

    // Sets the list of proposed new filenames.
    public void setNewFileNames(ArrayList<String> newFileNames) {
        this.newFileNames = newFileNames;
    }

    // Getters ---------------------------------------------------------------------------------------------

    // Returns the list of files selected for renaming.
    public ArrayList<File> getFilesToRename() {
        return filesToRename;
    }

    // Returns the list of proposed new filenames.
    public ArrayList<String> getNewFileNames() {
        return newFileNames;
    }

    // Returns whether the renaming operation was successful.
    public boolean isRenameSuccessful() {
        return renameSuccessful;
    }

    // Returns the number of successfully renamed files.
    public int getSuccessfulRenames() {
        return successfulRenames;
    }

    // Returns the number of files that failed to rename.
    public int getFailedRenames() {
        return failedRenames;
    }

    // Returns the names of files that could not be renamed.
    public ArrayList<String> getFailedFileNames() {
        return failedFileNames;
    }

    // Returns the error message from the renaming operation.
    public String getErrorMessage() {
        return errorMessage;
    }

}
