import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class WordCounterTool {

    public void countWords(String fileName) {
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                lineCount++;
                charCount += line.length();

                // Split by whitespace using regex, ignore empty strings
                String[] words = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }
            }

            // Display results
            System.out.println("📄 File Statistics:");
            System.out.println("----------------------------");
            System.out.println("Total Lines: " + lineCount);
            System.out.println("Total Words: " + wordCount);
            System.out.println("Total Characters: " + charCount);
            System.out.println("Good Bye \n From \n---  📄 File Statistics  --- \n Made By Sajid Hussain " );

        } catch (FileNotFoundException e) {
            System.out.println("⚠️ Error: File not found -> " + fileName);
        } catch (IOException e) {
            System.out.println("⚠️ Error reading file: " + e.getMessage());
        }
    }
}

