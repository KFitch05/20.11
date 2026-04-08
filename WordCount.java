import java.io.File;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class WordCount {

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Usage: java WordCount <filename>");
            System.exit(1);
        }

        // Create a TreeMap to hold words and counts
        Map<String, Integer> map = new TreeMap<>();

        try {
            File file = new File(args[0]);
            Scanner input = new Scanner(file);

            while (input.hasNext()) {
                String word = input.next();

                // Remove punctuation and convert to lowercase
                word = word.replaceAll("[^a-zA-Z]", "").toLowerCase();

                if (word.length() > 0) {
                    if (!map.containsKey(word)) {
                        map.put(word, 1);
                    } else {
                        map.put(word, map.get(word) + 1);
                    }
                }
            }

            input.close();

            // Display words in ascending order
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                System.out.println(entry.getKey() + "\t" + entry.getValue());
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}
