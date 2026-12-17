/*
 *  Project: Bulk File Renamer Tool
 *  Author: Andrew Guy
 *  Date: Dec 17, 2026
 *  Description: Adds additional GUI functionality
 */

package bulkfilerenamer;

import javafx.beans.property.SimpleStringProperty;

public class FileRow {
     private final SimpleStringProperty originalName;
        private final SimpleStringProperty newName;

        // constructor
        public FileRow(String originalName, String newName) {
            this.originalName = new SimpleStringProperty(originalName);
            this.newName = new SimpleStringProperty(newName);
        } // constructor

        // gets original filename
        public SimpleStringProperty originalNameProperty() {
            return originalName;
        } // end getter

        // gets new file name
        public SimpleStringProperty newNameProperty() {
            return newName;
        } // end getter

        // updates value in new filename column
        public void setNewName(String newName) {
            this.newName.set(newName);
        } // end setter
        
} //end class