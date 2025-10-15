/*
📖 Word Counter Tool
Concepts: FileReader, BufferedReader, Exception Handling

Read a text file (article.txt) and count:

Total lines
Total words
Total characters
Display the statistics in the console.

Handle missing file scenarios using FileNotFoundException.
 */

import java.io.File;

public class Main {
    public static void main(String[] args) {
        // Build a portable file path using File.separator// current working directory
        String fileName = "article.txt";
        String filePath = "src" + File.separator + fileName;

        WordCounterTool counter = new WordCounterTool();
        counter.countWords(filePath);
    }
}
