package bulkfilerenamer;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class RenamerGUI {

    @FXML
    private CheckBox numberingCheckBox;

    @FXML
    private TextField startingNumberField;

    @FXML
    private void initialize() {
        startingNumberField.disableProperty().bind(
                numberingCheckBox.selectedProperty().not()
        );
    }

    @FXML
    private Button browseButton;

    @FXML
    private Label selectionStatusLabel;

    private final List<File> selectedFiles = new ArrayList<>();

    @FXML
    private void handleBrowseFiles() {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Files to Rename");

        List<File> chosenFiles = fileChooser.showOpenMultipleDialog(
                browseButton.getScene().getWindow()
        );

        if (chosenFiles != null) {
            selectedFiles.clear();
            selectedFiles.addAll(chosenFiles);

            selectionStatusLabel.setText(
                    selectedFiles.size() + " files selected"
            );
        }
    }
}