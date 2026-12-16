/*
 *  Project: Bulk File Renamer Tool
 *  Author: Ross A. Wheatley
 *  Date: Dec 16, 2026
 *  Description: Tests the renaming functionality.
 */

package bulkfilerenamer;

import java.io.File;
import java.util.ArrayList;

public class TestRunner {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== Bulk File Renamer Tests ===\n");

        testPrefixAndSuffix();
        testNumbering();

        System.out.println("\nDone! Passed: " + passed + ", Failed: " + failed);
    }

    // Test 1: Adding a prefix and suffix keeps the file extension.
    public static void testPrefixAndSuffix() {
        RenameRule rule = new RenameRule("trip_", "_2026", false, 1);
        String result = rule.generateNewName("photo.jpg", 0);

        check("Prefix and suffix", "trip_photo_2026.jpg", result);
    }

    // Test 2: Sequential numbering increments for each file.
    public static void testNumbering() {
        RenameRule rule = new RenameRule("", "", true, 1);
        ArrayList<File> files = new ArrayList<>();
        files.add(new File("doc.txt"));
        files.add(new File("notes.txt"));

        ArrayList<String> results = rule.generateNewNames(files);

        check("Numbering first file", "doc_1.txt", results.get(0));
        check("Numbering second file", "notes_2.txt", results.get(1));
    }

    // Simple helper to compare expected and actual values.
    public static void check(String testName, String expected, String actual) {
        if (expected.equals(actual)) {
            System.out.println("PASS - " + testName);
            passed++;
        } else {
            System.out.println("FAIL - " + testName + " (expected: " + expected + ", got: " + actual + ")");
            failed++;
        }
    }
}
