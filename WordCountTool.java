import java.io.*;
import java.util.*;

public class WordCountTool {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file path: ");
        String filePath = sc.nextLine();

        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("❌ File not found!");
            return;
        }

        int lineCount = 0;
        int wordCount = 0;
        Map<String, Integer> wordFrequency = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                lineCount++;

                String[] words = line.trim().split("\\s+");
                wordCount += words.length;

                for (String word : words) {
                    word = word.toLowerCase().replaceAll("[^a-z]", ""); // remove punctuation
                    if (!word.isEmpty()) {
                        wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("⚠️ Error reading file: " + e.getMessage());
        }

        System.out.println("\n--- Word Count Summary ---");
        System.out.println("Total Lines: " + lineCount);
        System.out.println("Total Words: " + wordCount);
        System.out.println("\nTop 10 Frequent Words:");
        
        wordFrequency.entrySet()
                     .stream()
                     .sorted((a, b) -> b.getValue() - a.getValue())
                     .limit(10)
                     .forEach(entry -> 
                         System.out.println(entry.getKey() + ": " + entry.getValue())
                     );
    }
}
