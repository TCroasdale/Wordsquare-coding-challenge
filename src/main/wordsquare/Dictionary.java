package main.wordsquare;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * The Dictionary class stores all the available words, and provides methods to search
 * the dictionary, and lower the total number of applicable words.
 */
public class Dictionary {
	protected List<String> words;
	private final String DICT_PATH = "./dictionary.txt";
	
	public Dictionary() throws Exception {
		words = new ArrayList<String>();
		try (Scanner scanner = new Scanner(Paths.get(DICT_PATH))) {

		    // we read the file until all lines have been read
		    while (scanner.hasNextLine()) {
		        // we read one line and add it to our word list.
		        String row = scanner.nextLine();
		        words.add(row.toLowerCase());
		    }
		} catch (Exception e) {
		    System.out.println("Error: " + e.getMessage());
		    throw new Exception("failed to read dictionary");
		}
	}
	
	/**
	 * hasWord() returns true if str is found in this dictionary.
	 * @param str
	 * @return
	 */
	public boolean hasWord(String str) {
		boolean found = false;
		
		for (String w : this.words) {
			if (w == str) {
				found = true;
				continue;
			}
		}
		
		return found;
	}
	
	/**
	 * removeInvalidWords() will remove any words from the dictionary that definitely
	 * will not result in a valid word square. i.e the word is too long, or contains
	 * letters we cannot use.
	 * @param n The length of string we will need.
	 * @param letters The letters which we can use.
	 */
	public void removeInvalidWords(int n, LetterSet letters) {
		var newWords = new ArrayList<String>();
		for (String w : this.words) {
			boolean lengthOK = w.length() == n;
			boolean charsOK = letters.hasAll(w);

			if (lengthOK && charsOK) {
				newWords.add(w);
			}
		}
		
		System.out.printf("removed %d words from the dict, leaving %d\n", this.words.size() - newWords.size(), newWords.size());
		this.words = newWords;
	}
	
	/**
	 * findWord() takes a prefix, an available set of letters, and a list of excluded words and
	 * returns the first word that matches that criteria. If a word cannot be found a blank string is returned.
	 * @param prefix
	 * @param letters
	 * @param excludedWords
	 * @return The first word which matches the provided criteria, or a blank string if none can be found.
	 */
	public String findWord(String prefix, LetterSet letters, List<String> excludedWords) {
		// construct a map of character-> integer, so we can store how many of each character we can use.
		Map<Character, Integer> letterCounts = new HashMap<>(); 
		for (char c : letters.getSet()) {
			if (letterCounts.containsKey(c)) {
				letterCounts.put(c, letterCounts.get(c) + 1); 
			} else {
				letterCounts.put(c, 1);
			}
		}
		
		
		for (String w : this.words) {
			boolean prefixOK = w.startsWith(prefix);
			boolean wordExcluded = excludedWords.contains(w);
			
			// Checking if the letterset contains all the letters in this word,
			// and there is enough of each required letter in the set.
			boolean charsOK = true;
			Map<Character, Integer> letterCountsCopy = new HashMap<>(letterCounts);
			for (char c : w.toCharArray()) {
				if (!letterCountsCopy.containsKey(c)) {
					charsOK = false;
					break;
				}
				
				letterCountsCopy.put(c, letterCountsCopy.get(c) - 1);
				if (letterCountsCopy.get(c) < 0) {
					charsOK = false;
					break;
				}
			}
			
			if (prefixOK && charsOK && !wordExcluded) {
				return w;
			}
		}
		
		return "";
	}
}
