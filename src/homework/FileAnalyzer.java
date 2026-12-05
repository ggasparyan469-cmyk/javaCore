package homework;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;

public class FileAnalyzer {

    // Կարդալ ֆայլը և վերադարձնել ամբողջ պարունակությունը։
    public String readFile(String path) throws IOException {
        StringBuilder text = new StringBuilder();

        BufferedReader reader = new BufferedReader(new FileReader(path));

        String line;

        while ((line = reader.readLine()) != null) {
            text.append(line).append("\n");
        }

        reader.close();

        return text.toString();
    }

    // Հաշվել ֆայլում բոլոր բառերի քանակը։
    public int countWords(String path) throws IOException {
        String text = readFile(path).trim();

        if (text.isEmpty()) {
            return 0;
        }

        String[] words = text.split("\\s+");

        return words.length;
    }

    // Հաշվել բոլոր սիմվոլների քանակը։
    public int countCharacters(String path) throws IOException {
        String text = readFile(path);

        return text.length();
    }

    // Հաշվել տողերի քանակը։
    public int countLines(String path) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(path));

        int count = 0;

        while (reader.readLine() != null) {
            count++;
        }

        reader.close();

        return count;
    }

    // Հաշվել տրված բառի հանդիպումների քանակը։
    public int countWordOccurrences(String path, String word)
            throws IOException {

        String text = readFile(path);

        String[] words = text.split("[\\s.,!?;:]+");

        int count = 0;

        for (int i = 0; i < words.length; i++) {
            if (words[i].equalsIgnoreCase(word)) {
                count++;
            }
        }

        return count;
    }

    // Գտնել ամենաերկար բառը։
    public String findLongestWord(String path) throws IOException {
        String text = readFile(path);

        String[] words = text.split("[\\s.,!?;:]+");

        String longestWord = "";

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > longestWord.length()) {
                longestWord = words[i];
            }
        }

        return longestWord;
    }

    // Հաշվել տրված սիմվոլի հանդիպումների քանակը։
    public int countCharacter(String path, char c) throws IOException {
        String text = readFile(path);

        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == c) {
                count++;
            }
        }

        return count;
    }

    // Գտնել ամենաերկար տողը։
    public String findLongestLine(String path) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(path));

        String line;
        String longestLine = "";

        while ((line = reader.readLine()) != null) {
            if (line.length() > longestLine.length()) {
                longestLine = line;
            }
        }

        reader.close();

        return longestLine;
    }

    // BONUS 1 — Հաշվել նախադասությունների քանակը։
    public int countSentences(String path) throws IOException {
        String text = readFile(path).trim();

        if (text.isEmpty()) {
            return 0;
        }

        String[] sentences = text.split("[.!?]+");

        int count = 0;

        for (int i = 0; i < sentences.length; i++) {
            if (!sentences[i].trim().isEmpty()) {
                count++;
            }
        }

        return count;
    }

    // BONUS 2 — Փոխարինել տրված բառը մեկ այլ բառով։
    public String replaceWord(String path, String oldWord, String newWord)
            throws IOException {

        String text = readFile(path);

        return text.replaceAll(
                "(?i)\\b" + java.util.regex.Pattern.quote(oldWord) + "\\b",
                java.util.regex.Matcher.quoteReplacement(newWord)
        );
    }

    // BONUS 3 — Վերլուծության արդյունքները գրել նոր ֆայլում։
    public void writeAnalysisToFile(String path, String outputPath)
            throws IOException {

        FileWriter writer = new FileWriter(outputPath);

        writer.write("----- File Analysis -----\n");
        writer.write("Total words: " + countWords(path) + "\n");
        writer.write("Total characters: " + countCharacters(path) + "\n");
        writer.write("Total lines: " + countLines(path) + "\n");
        writer.write("Java occurrences: " +
                countWordOccurrences(path, "Java") + "\n");
        writer.write("Longest word: " + findLongestWord(path) + "\n");
        writer.write("Character 'a' count: " +
                countCharacter(path, 'a') + "\n");
        writer.write("Longest line: " + findLongestLine(path) + "\n");
        writer.write("Total sentences: " + countSentences(path) + "\n");

        writer.close();
    }
}
