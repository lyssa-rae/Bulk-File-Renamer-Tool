/*
 *  Project: Bulk File Renamer Tool
 *  Author: Ross A. Wheatley
 *  Date: Dec 3, 2026
 *  Description: Handles naming options such as prefixes, suffixes, and numbering.
 */

package bulkfilerenamer;

public class RenameRule {

    // Text to add to the beginning of each filename.
    private String prefix;

    // Text to add to the end of each filename (before the file extension).
    private String suffix;

    // Determines whether sequential numbering is applied to filenames.
    private boolean useNumbering;

    // The starting number to use when sequential numbering is enabled.
    private int startNumber;

    // Creates a RenameRule object with default naming options.
    public RenameRule() {
        prefix = "";
        suffix = "";
        useNumbering = false;
        startNumber = 1;
    }

    // Creates a RenameRule object with the specified naming options.
    public RenameRule(String prefix, String suffix, boolean useNumbering, int startNumber) {
        this.prefix = prefix;
        this.suffix = suffix;
        this.useNumbering = useNumbering;
        this.startNumber = startNumber;
    }

    // Returns the prefix added to filenames.
    public String getPrefix() {
        return prefix;
    }

    // Sets the prefix added to filenames.
    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    // Returns the suffix added to filenames.
    public String getSuffix() {
        return suffix;
    }

    // Sets the suffix added to filenames.
    public void setSuffix(String suffix) {
        this.suffix = suffix;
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

}
