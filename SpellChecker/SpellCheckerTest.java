import org.junit.Before;
import org.junit.Test;

import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.util.List;

import static org.junit.Assert.*;

public class SpellCheckerTest {
    private SpellChecker spellChecker;

    @Before
    public void setUp() {
        spellChecker = new SpellChecker();
    }

    @Test
    public void testLoadDictionary() throws IOException {
        // Create a temporary dictionary file
        String fileName = "testDictionary.txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("apple\n");
            writer.write("banana\n");
            writer.write("cherry\n");
        }

        // Load the dictionary
        boolean loaded = spellChecker.loadDictionary(fileName);
        assertTrue(loaded);

        // Check dictionary size
        assertEquals(3, spellChecker.size());

        // delete the temporary dictionary file
        File file = new File(fileName);
        file.delete();
    }

    @Test
    public void testIsValidWord() throws IOException {
        // Create a temporary dictionary file
        String fileName = "testDictionary.txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("apple\n");
            writer.write("banana\n");
            writer.write("cherry\n");
        }

        // Load the dictionary
        spellChecker.loadDictionary(fileName);

        // Test valid and invalid words
        assertTrue(spellChecker.isValidWord("apple"));
        assertTrue(spellChecker.isValidWord("banana"));
        assertFalse(spellChecker.isValidWord("grape"));

        // delete the temporary dictionary file
        File file = new File(fileName);
        file.delete();
    }

    @Test
    public void testGenerateSuggestions() throws IOException {
        // Create a temporary dictionary file
        String fileName = "testDictionary.txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("apple\n");
            writer.write("banana\n");
            writer.write("apply\n");
            writer.write("apples\n");
        }

        // Load the dictionary
        spellChecker.loadDictionary(fileName);

        // Generate suggestions for a misspelled word
        List<String> suggestions = spellChecker.generateSuggestions("appl");

        // Check that suggestions include valid words
        assertTrue(suggestions.contains("apple"));
        assertTrue(suggestions.contains("apply"));

        // Check that suggestions do not include non-existent words
        assertFalse(suggestions.contains("banana"));

        // delete the temporary dictionary file
        File file = new File(fileName);
        file.delete();
    }

    @Test
    public void testLoadDictionaryInvalidFile() {
        // Attempt to load a non-existent file
        boolean loaded = spellChecker.loadDictionary("nonexistent.txt");
        assertFalse(loaded);
    }

}
