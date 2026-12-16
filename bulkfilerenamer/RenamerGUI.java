/*
 *  Project: Bulk File Renamer Tool
 *  Author: Andrew Guy, Alyssa Fifer
 *  Date: Dec 16, 2026
 *  Description: Handles the GUI functions of the program
 */

package bulkfilerenamer;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.ComboBox;


public class RenamerGUI {
    
    // arrays
    private final FileManager fileManager = new FileManager();
    private final ArrayList<File> selectedFiles = new ArrayList<>();
    private final ArrayList<String> proposedNames = new ArrayList<>();
    private final ObservableList<FileRow> tableRows = FXCollections.observableArrayList();
    
    // GUI functions
    @FXML
    private Button browseButton;
    @FXML
    private Label selectionStatusLabel;
    @FXML
    private TableView<FileRow> fileTable;
    @FXML
    private TableColumn<FileRow, String> originalNameColumn;
    @FXML
    private TableColumn<FileRow, String> newNameColumn;
    @FXML
    private TextField baseNameField;
    @FXML
    private TextField prefixField;
    @FXML
    private TextField suffixField;
    @FXML
    private CheckBox numberingCheckBox;
    @FXML
    private TextField startingNumberField;
    @FXML
    private TextArea previewTextArea;
    @FXML
    private Button previewButton;
    @FXML
    private Button renameButton;
    @FXML
    private Label resultsLabel;
    @FXML
    private AnchorPane rootPane;
    @FXML
    private CheckBox highContrastCheckBox;
    @FXML
    private ComboBox<String> textSizeComboBox;

    // GUI methods 
    // initializes UI controls
    @FXML
    private void initialize() {
        startingNumberField.disableProperty().bind(
                numberingCheckBox.selectedProperty().not()
        );

        originalNameColumn.setCellValueFactory(cellData -> cellData.getValue().originalNameProperty());
        newNameColumn.setCellValueFactory(cellData -> cellData.getValue().newNameProperty());
        
        fileTable.setItems(tableRows);

        // High Contrast Mode
        highContrastCheckBox.selectedProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue) {
                        rootPane.getStyleClass().add("high-contrast");
                    } else {
                        rootPane.getStyleClass().remove("high-contrast");
                    }
                }
        );

        // Text Size Options
        textSizeComboBox.setItems(FXCollections.observableArrayList(
                "Default", "Large", "Extra Large"
        ));

        textSizeComboBox.setValue("Default");
        rootPane.getStyleClass().add("default-text");

        textSizeComboBox.setOnAction(event -> {
            String size = textSizeComboBox.getValue()
                    .toLowerCase()
                    .replace(" ", "-");

            rootPane.getStyleClass().removeAll(
                    "default-text", "large-text", "extra-large-text"
            );

            rootPane.getStyleClass().add(size + "-text");
        });
    } // end method
    
    // lets user browse and select files through Windows chooser dialog
    // uses FileManager class and FileChooser library functions
    @FXML
    private void handleBrowseFiles() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Files to Rename");

        List<File> chosenFiles = fileChooser.showOpenMultipleDialog(
                browseButton.getScene().getWindow()
        );

        if (chosenFiles != null && !chosenFiles.isEmpty()) {
            fileManager.setSelectedFiles(chosenFiles);
            proposedNames.clear();
            previewTextArea.clear();
            refreshTableFromManager();

            selectionStatusLabel.setText(
                    fileManager.getFileCount() + " file(s) selected"
            );
            resultsLabel.setText("Files loaded. Configure options and preview.");
        } // end if
    } // end method
    
    // lets user preview file names based upon their entries in prefix, base, and suffix fields
    // uses RenameRule class
    @FXML
    private void handlePreviewNames() {
        if (!fileManager.hasFiles()) {
            resultsLabel.setText("Please select files first.");
            return;
        } // end if

        // starting number when sequential nubmering box is checked
        int startNum = 1;
        if (numberingCheckBox.isSelected()) {
            try {
                startNum = Integer.parseInt(startingNumberField.getText().trim());
            } // end try
            catch (NumberFormatException e) {
                resultsLabel.setText("Invalid starting number. Please enter a whole number.");
                return;
            } // end catch
        } // end if

        RenameRule rule = new RenameRule(
        prefixField.getText(),suffixField.getText(),numberingCheckBox.isSelected(),startNum);

        String baseNameInput = baseNameField.getText().trim();
        ArrayList<File> files = fileManager.getSelectedFiles();
        proposedNames.clear();
        StringBuilder previewBuilder = new StringBuilder();

        for (int i = 0; i < files.size(); i++) {
            File file = files.get(i);
            String originalName = file.getName();

            // separtes file name from file extension
            String nameWithoutExt = originalName;
            String extension = "";
            int dotIndex = originalName.lastIndexOf('.');
            if (dotIndex > 0) {
                nameWithoutExt = originalName.substring(0, dotIndex);
                extension = originalName.substring(dotIndex);
            } // end if

            // constructs new file name from user given rules
            String coreName = baseNameInput.isEmpty() ? nameWithoutExt : baseNameInput;
            String numberPart = rule.isUseNumbering() ? "_" + (rule.getStartNumber() + i) : "";

            String newFileName = rule.getPrefix() + coreName + rule.getSuffix() + numberPart + extension;
            proposedNames.add(newFileName);

            tableRows.get(i).setNewName(newFileName);
            previewBuilder.append(originalName).append("  ->  ").append(newFileName).append("\n");
        } // end for

        previewTextArea.setText(previewBuilder.toString());
        resultsLabel.setText("Preview generated. Click 'Rename Files' to apply.");
    } // end method

    // executes the file rename function 
    // uses the BulkRenamer class
    @FXML
    private void handleRenameFiles() {
        if (!fileManager.hasFiles()) {
            resultsLabel.setText("No files selected to rename.");
            return;
        }

        // regenerates names so any edits made after clicking Preview are applied
        handlePreviewNames();
        if (proposedNames.size() != fileManager.getFileCount()) {
            return;
        }

        BulkRenamer renamer = new BulkRenamer(fileManager.getSelectedFiles(), proposedNames);
        renamer.renameFiles();

        if (!renamer.getErrorMessage().isEmpty()) {
            resultsLabel.setText("Error: " + renamer.getErrorMessage());
            return;
        }

        // refreshes table with updated File references from FileManager
        refreshTableFromManager();
        proposedNames.clear();
        previewTextArea.clear();

        if (renamer.isRenameSuccessful()) {
            resultsLabel.setText("Success! Renamed " + renamer.getSuccessfulRenames() + " file(s).");
        } //end if
        else {
            resultsLabel.setText("Completed with errors. Renamed: " + renamer.getSuccessfulRenames()
                    + " | Failed: " + renamer.getFailedRenames()
                    + " (" + String.join(", ", renamer.getFailedFileNames()) + ")");
        } // end else
    } // end method
    
    // synchronizes TableView rows with the list of files stored in FileManager
    private void refreshTableFromManager() {
        tableRows.clear();
        for (File file : fileManager.getSelectedFiles()) {
            tableRows.add(new FileRow(file.getName(), ""));
        } // end for
    } // end method

    // FileRow class    
    public static class FileRow {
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
    
} // end class