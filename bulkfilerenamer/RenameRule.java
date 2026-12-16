/*
 *  Project: Bulk File Renamer Tool
 *  Author: Ross A. Wheatley
 *  Date: Dec 3, 2026
 *  Description: Handles naming options such as prefixes, suffixes, and numbering.
 */

package bulkfilerenamer;

import java.io.File;
import java.util.ArrayList;

public class RenameRule {

    // Text to add to the beginning of each filename.
    private String prefix;

    // Text to add to the end of each filename (before the file extension).
    private String suffix;

    // Determines whether sequential numbering is applied to filenames.
    private boolean useNumbering;

    // The starting number to use when sequential numbering is enabled.
    private int startNumber;

    // Determines whether the original filename is removed instead of kept.
    private boolean overrideName;

    // Creates a RenameRule object with default naming options.
    public RenameRule() {
        prefix = "";
        suffix = "";
        useNumbering = false;
        startNumber = 1;
        overrideName = false;
    }

    // Creates a RenameRule object with the specified naming options.
    public RenameRule(String prefix, String suffix, boolean useNumbering, int startNumber) {
        this(prefix, suffix, useNumbering, startNumber, false);
    }

    // Creates a RenameRule object with all naming options including overrideName.
    public RenameRule(String prefix, String suffix, boolean useNumbering, int startNumber, boolean overrideName) {
        this.prefix = (prefix != null) ? prefix : "";
        this.suffix = (suffix != null) ? suffix : "";
        this.useNumbering = useNumbering;
        this.startNumber = startNumber;
        this.overrideName = overrideName;
    }

    // Applies this rule to a single filename at the given 0-based index.
    public String generateNewName(String originalFileName, int index) {
        if (originalFileName == null || originalFileName.isEmpty()) {
            return "";
        }

        String safePrefix = (prefix != null) ? prefix : "";
        String safeSuffix = (suffix != null) ? suffix : "";

        // Separate base filename from extension (ignore a leading dot like ".gitignore").
        int dotIndex = originalFileName.lastIndexOf('.');
        String baseName;
        String extension;
        if (dotIndex > 0) {
            baseName = originalFileName.substring(0, dotIndex);
            extension = originalFileName.substring(dotIndex);
        } else {
            baseName = originalFileName;
            extension = "";
        }

        String combinedBase = overrideName
                ? (safePrefix + safeSuffix)
                : (safePrefix + baseName + safeSuffix);

        String numberPart = "";
        if (useNumbering) {
            int currentNumber = startNumber + index;
            String separator = (combinedBase.isEmpty()
                    || combinedBase.endsWith("_")
                    || combinedBase.endsWith("-")
                    || combinedBase.endsWith(" "))
                    ? ""
                    : "_";
            numberPart = separator + currentNumber;
        }

        // Prevent producing an extension-only name when overriding with no text or numbering.
        if (overrideName && combinedBase.isEmpty() && numberPart.isEmpty()) {
            return "";
        }

        return combinedBase + numberPart + extension;
    }

    // Generates proposed new filenames for a list of files.
    public ArrayList<String> generateNewNames(ArrayList<File> files) {
        ArrayList<String> generatedNames = new ArrayList<>();
        if (files == null) {
            return generatedNames;
        }

        for (int i = 0; i < files.size(); i++) {
            File file = files.get(i);
            String originalName = (file != null) ? file.getName() : "";
            generatedNames.add(generateNewName(originalName, i));
        }
        return generatedNames;
    }

    // Returns the prefix added to filenames.
    public String getPrefix() {
        return prefix;
    }

    // Sets the prefix added to filenames.
    public void setPrefix(String prefix) {
        this.prefix = (prefix != null) ? prefix : "";
    }

    // Returns the suffix added to filenames.
    public String getSuffix() {
        return suffix;
    }

    // Sets the suffix added to filenames.
    public void setSuffix(String suffix) {
        this.suffix = (suffix != null) ? suffix : "";
    }

    // Returns whether sequential numbering is enabled.
    public boolean isUseNumbering() {
        return useNumbering;
    }

    // Sets whether sequential numbering is enabled.
    public void setUseNumbering(boolean useNumbering) {
        this.useNumbering = useNumbering;
    }

    // Returns the starting number for sequential numbering.
    public int getStartNumber() {
        return startNumber;
    }

    // Sets the starting number for sequential numbering.
    public void setStartNumber(int startNumber) {
        this.startNumber = startNumber;
    }

    // Returns whether the existing filename is completely overridden.
    public boolean isOverrideName() {
        return overrideName;
    }

    // Sets whether the existing filename is completely overridden.
    public void setOverrideName(boolean overrideName) {
        this.overrideName = overrideName;
    }

}
