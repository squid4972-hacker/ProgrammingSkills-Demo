import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create an instance of the SpellCheck class
        SpellChecker spellChecker = new SpellChecker();
        Scanner input = new Scanner(System.in);

        // Load the dictionary file into the hash table
        do {
            System.out.print("Enter the dictionary file name: ");
            String dictFileName = input.nextLine();
            if (spellChecker.loadDictionary(dictFileName)) {
                System.out.println("Dictionary loaded successfully from " + dictFileName);
                System.out.println(spellChecker.size() + " words loaded");
                break;
            }
            System.out.println("Error: Unable to open file " + dictFileName);
        } while (true);

        // Perform spell check on the input file
        String word;
        List<String> suggestions;

        do {
            System.out.println("Please enter a word to check or type 'exit' to quit: ");
            word = input.nextLine();
            if (word.equals("exit")) {
                break;
            }
            if (spellChecker.isValidWord(word)) {
                System.out.println("The word " + word + " is spelled correctly");
                continue;
            }
            System.out.println("The word " + word + " is misspelled");
            suggestions = spellChecker.generateSuggestions(word);
            System.out.println("Suggestions to " + word + ":");
            for (String suggestion : suggestions) {
                System.out.println("  " + suggestion);
            }
        } while (true);

    }
}