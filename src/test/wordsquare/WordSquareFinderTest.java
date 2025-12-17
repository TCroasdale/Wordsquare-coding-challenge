package test.wordsquare;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.wordsquare.Dictionary;
import main.wordsquare.LetterSet;
import main.wordsquare.WordSquareFinder;

class WordSquareFinderTest {
	
	Dictionary testDict;
	Dictionary fullDict;
	
	@BeforeEach
	void testBefore() {
		try {
			testDict = new TestDictionary();
			fullDict = new Dictionary();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	List<String> performSearch(Dictionary dict, int n, LetterSet ls) throws Exception {
		List<String> words;

    	WordSquareFinder wsf = new WordSquareFinder(n, ls, dict);
    	return wsf.Search();
	}

	@Test
	void test4WordSearchOnTestDict() {
	    int n = 4;
	    LetterSet ls = new LetterSet("aaccdeeeemmnnnoo");
	    List<String> expected = Arrays.asList("moan", "once", "acme", "need");
	    
	    Dictionary dict;
	    List<String> words;
		try {
			dict = new TestDictionary((TestDictionary) testDict);
			dict.removeInvalidWords(n, ls);
		    words = performSearch(dict, n, ls);
		} catch (Exception e) {
			fail("received exception from search");
			return;
		}
	    
	    for (int i = 0; i < words.size(); i++) {
	    	if (words.get(i) != expected.get(i)) {
	    		fail(String.format("word %s does not match expected word %s", words.get(i), expected.get(i)));
	    	}
	    }
	}
	
	@Test
	void test4WordSearchOnRealDict() {
	    int n = 4;
	    LetterSet ls = new LetterSet("aaccdeeeemmnnnoo");
	    List<String> expected = Arrays.asList("moan", "once", "acme", "need");
	    
	    Dictionary dict;
	    List<String> words;
		try {
			dict = new Dictionary();
			dict.removeInvalidWords(n, ls);
		    words = performSearch(dict, n, ls);
		} catch (Exception e) {
			fail("received exception from search");
			return;
		}
	    
	    for (int i = 0; i < words.size(); i++) {
	    	if (words.get(i) != expected.get(i)) {
	    		fail(String.format("word %s does not match expected word %s", words.get(i), expected.get(i)));
	    	}
	    }
	}
	
	@Test
	void test5WordSearchOnTestDict() {
	    int n = 5;
	    LetterSet ls = new LetterSet("aaaeeeefhhmoonssrrrrttttw");
	    List<String> expected = Arrays.asList("feast", "earth", "armor", "stone", "threw");
	    
	    List<String> words;
	    try {
			Dictionary dict = new TestDictionary((TestDictionary) testDict);
			dict.removeInvalidWords(n, ls);

	    	WordSquareFinder wsf = new WordSquareFinder(n, ls, dict);
	    	words = wsf.Search();
	    } catch (Exception e) {
	    	e.printStackTrace();
	    	return;
	    }
	    
	    for (int i = 0; i < words.size(); i++) {
	    	if (words.get(i) != expected.get(i)) {
	    		fail(String.format("word %s does not match expected word %s", words.get(i), expected.get(i)));
	    	}
	    }
	}
	
	@Test
	void test5WordSearchOnTestDictB() {
	    int n = 5;
	    LetterSet ls = new LetterSet("aabbeeeeeeeehmosrrrruttvv");
	    List<String> expected = Arrays.asList("heart", "ember", "above", "revue", "trees");
	    
	    List<String> words;
	    try {
			Dictionary dict = new TestDictionary((TestDictionary) testDict);
			dict.removeInvalidWords(n, ls);

	    	WordSquareFinder wsf = new WordSquareFinder(n, ls, dict);
	    	words = wsf.Search();
	    } catch (Exception e) {
	    	e.printStackTrace();
	    	return;
	    }
	    
	    for (int i = 0; i < words.size(); i++) {
	    	if (words.get(i) != expected.get(i)) {
	    		fail(String.format("word %s does not match expected word %s", words.get(i), expected.get(i)));
	    	}
	    }
	}
	
	@Test
	void test7WordSearchOnTestDict() {
	    int n = 7;
	    LetterSet ls = new LetterSet("aaaaaaaaabbeeeeeeedddddggmmlloooonnssssrrrruvvyyy");
	    List<String> expected = Arrays.asList("bravado", "renamed", "analogy", "valuers", "amoebas", "degrade", "odyssey");
	    
	    List<String> words;
	    try {
			Dictionary dict = new TestDictionary((TestDictionary) testDict);
			dict.removeInvalidWords(n, ls);

	    	WordSquareFinder wsf = new WordSquareFinder(n, ls, dict);
	    	words = wsf.Search();
	    } catch (Exception e) {
	    	e.printStackTrace();
	    	return;
	    }
	    
	    for (int i = 0; i < words.size(); i++) {
	    	if (words.get(i) != expected.get(i)) {
	    		fail(String.format("word %s does not match expected word %s", words.get(i), expected.get(i)));
	    	}
	    }
	}

	
}
