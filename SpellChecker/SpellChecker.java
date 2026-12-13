import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;


class SpellChecker {
private HashSet dictionary = new HashSet(997);

	public boolean loadDictionary(String fileName) {
		try (Scanner scnr = new Scanner(new File(fileName))){
			while (scnr.hasNextLine()) {
                String temp = (scnr.nextLine().trim());
                if (!temp.isEmpty()) {
                	dictionary.add(temp);
                }
            }
            return true;
		}
		catch (FileNotFoundException e) {
			return false;
		}
	}
	public int size() {
		return dictionary.size();
	}
	public boolean isValidWord(String word) {
		return dictionary.contains(word);
	}
	public List<String> generateSuggestions(String word){
		ArrayList<String> suggestions = new ArrayList<>();
		for (int i = 0; i < word.length(); ++i) {
			String candidate = word.substring(0, i) + word.substring(i + 1);
			if (dictionary.contains(candidate) && !suggestions.contains(candidate)) {
				suggestions.add(candidate);
			}
		}
		for (int i = 0; i <= word.length(); ++i) {
		    for (char c = 'a'; c <= 'z'; c++) {
		        String candidate = word.substring(0, i) + c + word.substring(i);
		        if (dictionary.contains(candidate) && !suggestions.contains(candidate)) {
		            suggestions.add(candidate);
		        }
		    }
		}
		
		for (int i = 0; i < word.length(); ++i) {
		    for (char c = 'a'; c <= 'z'; c++) {
		        String candidate = word.substring(0, i) + c + word.substring(i + 1);
		        if (dictionary.contains(candidate) && !suggestions.contains(candidate)) {
		            suggestions.add(candidate);
		        }
		    }
		}          

		return suggestions;
	}
}