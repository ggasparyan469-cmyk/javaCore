package homework;
import java.io.IOException;

public class FileAnalyzerMain {

    public static void main(String[] args) {

        FileAnalyzer analyzer = new FileAnalyzer();

        String path = "sample.txt";

        try {
            System.out.println("----- File Content -----");
            System.out.println(analyzer.readFile(path));

            System.out.println("Total words: " +
                    analyzer.countWords(path));

            System.out.println("Total characters: " +
                    analyzer.countCharacters(path));

            System.out.println("Total lines: " +
                    analyzer.countLines(path));

            System.out.println("Java occurrences: " +
                    analyzer.countWordOccurrences(path, "Java"));

            System.out.println("Longest word: " +
                    analyzer.findLongestWord(path));

            System.out.println("Character 'a' count: " +
                    analyzer.countCharacter(path, 'a'));

            System.out.println("Longest line: " +
                    analyzer.findLongestLine(path));

            // BONUS 1 — Count Sentences
            System.out.println("Total sentences: " +
                    analyzer.countSentences(path));

            // BONUS 2 — Replace Word
            System.out.println("----- Replaced Text -----");
            System.out.println(
                    analyzer.replaceWord(path, "Java", "Python")
            );

            // BONUS 3 — Write Analysis To File
            analyzer.writeAnalysisToFile(path, "report.txt");

            System.out.println("Report created successfully!");

        } catch (IOException e) {
            System.out.println("Error: File could not be read!");
            System.out.println(e.getMessage());
        }
    }
}
