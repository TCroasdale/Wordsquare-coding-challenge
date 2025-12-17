package main.wordsquare;

import java.util.ArrayList;
import java.util.List;

/**
 * WordSquareFinder is an object which will use a deptch-first search to find a matching
 * word square that matches a specified criteria.
 */
public class WordSquareFinder {
	private int N;
	private LetterSet letterSet;
	private Dictionary dict;
	
	/**
	 * 
	 * @param n The size of the word square
	 * @param ls The letter set to use
	 * @param d The dictionary of words to use
	 * @throws Exception if the letter set isn't big enough to make a word square.
	 */
	public WordSquareFinder(int n, LetterSet ls, Dictionary d) throws Exception {
		N = n;
		letterSet = ls;
		dict = d;
		
		if (n * n < ls.size()) {
			throw new Exception("letter set must be large enough for n^2");
		}
	}
	
	/**
	 * Search() will attempt to find a valid word square using a depth-first search process.
	 * It works using recursion, back tracking every time it fails. 
	 * @return an ordered list of words for the word square.
	 * @throws Exception If a word square cannot be found.
	 */
	public List<String> Search() throws Exception {
		List<String> failedStarts = new ArrayList<String>();
		List<String> words = new ArrayList<String>();
		String firstWord = "";
		System.out.printf("starting search with letters: %s\n", letterSet.toString());
		
		do {
			firstWord = dict.findWord("", letterSet, failedStarts); 
			words = new ArrayList<>();
			words.add(firstWord);
			

			words = findNextWord(letterSet.without(firstWord), words);
			
			if (words.size() == N) {
				break;
			}
			
			if (words.size() != N) {
				failedStarts.add(firstWord);
			}
		} while (firstWord != "");
		
		if (words.size() < N) {
			throw new Exception("failed to find a valid word square.");
		}
		
		return words;
	}
	
	
	/**
	 * findNextWord() continues the search for the next word in the square.
	 * @param letters The letters still left in the letter set, with letters already used removed.
	 * @param wordsFound The list of words already found.
	 * @return
	 */
	private List<String> findNextWord(LetterSet letters, List<String> wordsFound) {
		if (wordsFound.size() == N) {
			return wordsFound;
		}
		
		List<String> excludeWords = new ArrayList<String>();
		excludeWords.addAll(wordsFound);
		List<String> words = new ArrayList<String>();
		String word = "";
		String prefix = createPrefix(wordsFound);
			
		do {
			word = dict.findWord(prefix, letters, excludeWords);
			if (word == "") {
				break;
			}
			var newWords = new ArrayList<String>();
			newWords.addAll(wordsFound);
			newWords.add(word);
			
			
			words = findNextWord(letters.without(word), newWords);
			
			if (words.size() == N) {
				break;
			}
			
			if (words.size() != N) {
				excludeWords.add(word);
			}
		} while (word != "");
		
		return words;
	}
	
	/**
	 * createPrefix() figures out the prefix of the next word in the list, from the ones already found.
     * for example if you have found rose, oven, the next prefix will be "se"
	 * @param words The list of words already found
	 * @return The prefix for the next word.
	 */
	public String createPrefix(List<String> words) {
		if (words.size() == 0) {
			return "";
		}
		
		int charIndex = words.size();
		String prefix = "";
		for (int i = 0; i < charIndex; i++) {
			String w = words.get(i);
			String c = Character.toString(w.charAt(charIndex));
			prefix += c;
		}
		
		return prefix;
	}
}
