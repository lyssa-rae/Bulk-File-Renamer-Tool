# Bulk File Renamer Tool

## Project Description
Our Bulk File Renamer Tool is a program designed to help users rename multiple files at once, making file organization faster and easier.

## Contributors
- Alyssa Fifer (@lyssa-rae)
- Andrew Guy (@ggggumdrop)
- Ross Wheatley (@raw-wheat-code)

## Class Distribution

Our team will develop a Bulk File Renamer Tool using the following classes:

| Class | Purpose | Assigned Contributor |
|---|---|---|
| `BulkRenamer.java` | Handles the actual file-renaming process. | Alyssa Fifer |
| `FileManager.java` | Handles folder selection and retrieving files. | Andrew Guy |
| `RenameRule.java` | Handles naming options such as prefixes, suffixes, and numbering. | Ross Wheatley |
| `RenamerGUI.java` | Provides the graphical interface users interact with to select files and choose renaming options. | Shared |
| `Main.java` | Serves as the starting point of the program and launches the application. | Shared |
| `TestRunner.java` | Tests the renaming functionality and checks that the program handles errors correctly. | Shared |

All team members will collaborate on integrating the classes, developing the graphical interface, and testing the completed application.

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
