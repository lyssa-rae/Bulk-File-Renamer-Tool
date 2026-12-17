# Bulk File Renamer Tool

## Project Description
The Bulk File Renamer Tool is a Java application that allows users to rename multiple files at once. It is designed to make file organization faster and easier by providing options for prefixes, suffixes, and sequential numbering.

The application includes a graphical user interface (GUI) that allows users to select files, customize naming options, preview new filenames, and rename files in one operation.

Accessibility was also considered during development. The interface includes a high-contrast mode and adjustable text sizes to improve readability and usability.

## Contributors
- Alyssa Fifer ([@lyssa-rae](https://github.com/lyssa-rae))
- Andrew Guy ([@ggggumdrop](https://github.com/ggggumdrop))
- Ross Wheatley ([@raw-wheat-code](https://github.com/raw-wheat-code))

## Class Distribution

Our team will develop a Bulk File Renamer Tool using the following classes:

| Class | Purpose | Assigned Contributor |
|---|---|---|
| `BulkRenamer.java` | Handles the file-renaming process, including applying new filenames to selected files. | Alyssa Fifer |
| `FileManager.java` | Handles selecting folders, retrieving files, and managing the file list. | Andrew Guy |
| `FileRow.java` | Adds additional GUI text functionality, through the use of SimpleStringProperty | Andrew Guy |
| `RenameRule.java` | Handles naming options, including prefixes, suffixes, and numbering. | Ross Wheatley |
| `RenamerGUI.java` | Controls the graphical interface and connects user actions to the application's functionality. | Shared |
| `RenamerGUI.fxml` | Defines the layout and components of the graphical user interface. | Shared |
| `renamer-style.css` | Controls the application's visual appearance, including colors, buttons, high-contrast mode, and text-size options. | Alyssa Fifer |
| `Main.java` | Serves as the entry point and launches the application. | Shared |
| `TestRenamer.java` | Contains tests for the file-renaming functionality and error handling. | Shared |

Team members collaborated on integrating the classes, developing the interface, and testing the completed application.

## Interface Functionality

The application provides the following features:

- **Select Files:** Browse and select files to rename.
- **Selected Files:** View the files selected for renaming.
- **Rename Options:** Customize filenames using prefixes, suffixes, and sequential numbering.
- **Preview New Filenames:** Preview the proposed filenames before applying changes.
- **Rename Files:** Apply the selected naming options to the files.
- **High Contrast Mode:** Switch to a high-contrast color scheme to improve visibility.
- **Adjustable Text Size:** Choose between Default, Large, and Extra Large text sizes.

## Requirements

- **Java Development Kit (JDK) 25** (or newer)
- **JavaFX SDK 27.0.1.1** (matching `RenamerGUI.fxml`), downloaded from [Gluon OpenJFX](https://gluonhq.com/products/javafx/)
  - *Alternative:* Install [BellSoft Liberica JDK 25 **Full**](https://bell-sw.com/pages/downloads/) (which bundles JavaFX directly into the JDK—no separate JavaFX SDK or module flags required).
- *(Optional, for VS Code)* **Extension Pack for Java** (`vscjava.vscode-java-pack`)

## Setup & How to Run

### Option 1: Run in VS Code (with separate JavaFX SDK)

1. Clone this repository and open the folder in VS Code.
2. Create `.vscode/settings.json` (this file is gitignored so your local paths stay private) and replace the paths below with your local JDK and JavaFX SDK paths:
   ```json
   {
       "java.configuration.runtimes": [
           {
               "name": "JavaSE-25",
               "path": "C:\\path\\to\\jdk-25",
               "default": true
           }
       ],
       "java.project.referencedLibraries": [
           "lib/**/*.jar",
           "C:/path/to/javafx-sdk-27.0.1.1/lib/*.jar"
       ],
       "java.debug.settings.vmArgs": "--module-path C:/path/to/javafx-sdk-27.0.1.1/lib --add-modules javafx.controls,javafx.fxml --enable-native-access=javafx.graphics"
   }
   ```
3. *(Optional, for `F5` / Run & Debug panel)* Create `.vscode/launch.json`:
   ```json
   {
       "version": "0.2.0",
       "configurations": [
           {
               "type": "java",
               "name": "Launch Bulk File Renamer",
               "request": "launch",
               "mainClass": "bulkfilerenamer.Main",
               "vmArgs": "--module-path C:/path/to/javafx-sdk-27.0.1.1/lib --add-modules javafx.controls,javafx.fxml --enable-native-access=javafx.graphics"
           }
       ]
   }
   ```
4. If JavaFX imports still show errors, open the Command Palette (`Ctrl+Shift+P` / `Cmd+Shift+P`) and run **`Java: Clean Java Language Server Workspace`** → **Reload and delete**.
5. Open `bulkfilerenamer/Main.java` and click **Run** (or press `F5`).

### Option 2: Run from the Command Line

From the project root directory, replace `<PATH_TO_JAVAFX_LIB>` with the path to your JavaFX SDK `lib` folder (for example, `D:\Programs\javafx-sdk-27.0.1.1\lib`):

**Windows (PowerShell):**
```powershell
javac --module-path "<PATH_TO_JAVAFX_LIB>" --add-modules javafx.controls,javafx.fxml -d out bulkfilerenamer\*.java
java --module-path "<PATH_TO_JAVAFX_LIB>" --add-modules javafx.controls,javafx.fxml --enable-native-access=javafx.graphics -cp "out;." bulkfilerenamer.Main
```

**macOS / Linux / Git Bash:**
```bash
javac --module-path "<PATH_TO_JAVAFX_LIB>" --add-modules javafx.controls,javafx.fxml -d out bulkfilerenamer/*.java
java --module-path "<PATH_TO_JAVAFX_LIB>" --add-modules javafx.controls,javafx.fxml --enable-native-access=javafx.graphics -cp "out:." bulkfilerenamer.Main
```

> **Note:** On Git Bash on Windows, use `;` instead of `:` in `-cp "out;."`. If you use **Liberica JDK 25 Full**, you can omit `--module-path` and `--add-modules`.

## **Credits and Resources**

### **JavaFX Development**

- [Gluon JavaFX SDK](https://gluonhq.com/products/javafx/) — JavaFX SDK used for application development.
- [OpenJFX Documentation](https://openjfx.io/) — JavaFX documentation and development resources.
- [Gluon Scene Builder](https://gluonhq.com/products/scene-builder/) — Visual tool used to design the JavaFX interface.

### **Accessibility Resources**

- [Dev.java – Accessibility in JavaFX](https://dev.java/learn/javafx/a11y/) — JavaFX accessibility guidance covering assistive technologies, accessible controls, and inclusive interface design.
- [Dev.java – Build an Accessible JavaFX Application](https://dev.java/learn/javafx/a11y/example/) — Practical examples of high-contrast styling, keyboard navigation, accessible labels, and JavaFX interface design.
- [W3C Web Accessibility Initiative (WAI)](https://www.w3.org/WAI/tips/designing/) — Accessibility design guidance, including color contrast, readable text, identifiable interface controls, and visual organization.
