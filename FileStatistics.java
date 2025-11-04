import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Reads a text file and computes statistics:
 * total lines, words, and characters.
 * Stores results in an array and prints them.
 *
 * @author Beni Nkongolo
 * @version 1.0
 * @since 2025-11-01
 */
public final class FileStatistics {

    // Private constructor to prevent instantiation
    private FileStatistics() { }

    /**
     * Gives info about a text file.
     * @param args Command-line arguments (not used).
     */
    public static void main(final String[] args) {
        // Reads the file named input.txt
        String filename = "input.txt";

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try {
            File file = new File(filename);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lineCount++;

                // Count words (split by whitespace)
                String[] words = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }

                // Count characters (including spaces)
                charCount += line.length();
            }

            scanner.close();

            // Store results in an array
            int[] stats = {lineCount, wordCount, charCount};

            // Output the results
            System.out.println("File: " + filename);
            System.out.println("Total Lines: " + stats[0]);
            System.out.println("Total Words: " + stats[1]);
            System.out.println("Total Characters: " + stats[2]);

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found -> " + filename);
        }
    }
}
