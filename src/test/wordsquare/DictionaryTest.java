package test.wordsquare;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.wordsquare.Dictionary;
import main.wordsquare.LetterSet;

class DictionaryTest {
	
	Dictionary dict;
	
	@BeforeEach
	void testBefore() {
		try {
			dict = new TestDictionary();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	void failTest(String testname, String error, Object... args) {
		fail("FAIL " + testname + " " + String.format(error, args));
	}
	
	@Test
	void testHasWord() {
		class hasWordTestData {
			public String name;
			public String input;
			public boolean expected;
			public hasWordTestData(String name, String input, boolean expected) {
				this.name = name;
				this.input = input;
				this.expected = expected;
			}
		};
		List<hasWordTestData> tests = Arrays.asList(
				new hasWordTestData("correctly returns if word preset", "armor", true),
				new hasWordTestData("correctly returns if word not preset", "nonpresent", false)
		);
		
		for (var test : tests) {
			var actual = dict.hasWord(test.input);
				
			if (actual != test.expected) {
				failTest(test.name, "expected dict.hasWord(%s)=%d, actual=%d", test.input, test.expected, actual);
			}
		}
	}
	
	@Test
	void testRemoveInvalidWords() {
		var fourLetterWords = Arrays.asList("moan", "once", "acme", "need");
		var fiveLetterWords = Arrays.asList("feast", "earth", "armor", "stone", "threw", "heart", "ember", "above", "revue", "trees");
		var sevenLetterWords = Arrays.asList("bravado", "renamed", "analogy", "valuers", "amoebas", "degrade", "odyssey");
		var allWords = Arrays.asList("moan", "once", "acme", "need", "feast", "earth", "armor", "stone", "threw", "heart", "ember", "above", "revue", "trees", "bravado", "renamed", "analogy", "valuers", "amoebas", "degrade", "odyssey");
		
		class removeTestData {
			public String name;
			public int N;
			public String Letters;
			public List<String> expWordsRemoved;
			public List<String> expWordsRemained;
			public removeTestData(String name, int N, String Letters, List<String> removed, List<String> remained) {
				this.name = name;
				this.N = N;
				this.Letters = Letters;
				this.expWordsRemoved = removed;
				this.expWordsRemained = remained;
			}
		};
		List<removeTestData> tests = Arrays.asList(
				new removeTestData("correctly removes all 7 letter words", 4, "moanced", sevenLetterWords, fourLetterWords),
				new removeTestData("correctly removes all 5 letter words", 4, "moanced", fiveLetterWords, fourLetterWords),
				new removeTestData("correctly removes all 4 letter words", 7, "bravdoremnlgyvus", fourLetterWords, sevenLetterWords),
				new removeTestData("correctly removes all but moan", 4, "moan", sevenLetterWords, Arrays.asList("moan")),
				new removeTestData("correctly removes all words", 5, "moan", allWords, Arrays.asList())
				
		);
		
		for (var test : tests) {
			TestDictionary dictCopy;
			try {
				dictCopy = new TestDictionary((TestDictionary)dict);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				failTest(test.name, "failed to clone dictionary");
				return;
			}
			
			dictCopy.removeInvalidWords(test.N, new LetterSet(test.Letters));
			
			for (var word : test.expWordsRemoved) {
				if (dictCopy.hasWord(word)) {
					failTest(test.name, "expected word %s to be removed, but is still present in dictionary.", word);
				}
			}
			
			for (var word : test.expWordsRemained) {
				if (!dictCopy.hasWord(word)) {
					failTest(test.name, "expected word %s to be present, but has been removed from dictionary.", word);
				}
			}
			
		}
	}
	
	@Test
	void testFindWord() {
		class findWordData {
			public String name;
			public String prefix;
			public String letters;
			public List<String> excludedWords;
			public String expectedWord;
			public findWordData(String name, String prefix, String letters, List<String> excludedWords, String expectedWord) {
				this.name = name;
				this.prefix = prefix;
				this.letters = letters;
				this.excludedWords = excludedWords;
				this.expectedWord = expectedWord;
			}
		};
		List<findWordData> tests = Arrays.asList(
				new findWordData("finds first word ", "", "moanced", new ArrayList<>(), "moan"),
				new findWordData("finds first word when mroe than enough letters in set", "", "mmooaanncceedd", new ArrayList<>(), "moan"),
				new findWordData("finds second word when first is excluded", "", "moanced", Arrays.asList("moan"), "once"),
				new findWordData("finds second word when first is not in letter set", "", "onced", new ArrayList<>(), "once"),
				new findWordData("finds second word when first doesn't match prefix", "o", "moanced", new ArrayList<>(), "once"),
				new findWordData("finds first word that matches longer prefix", "acm", "moanced", new ArrayList<>(), "acme"),
				new findWordData("returns blank string when none match prefix", "abcd", "moanced", new ArrayList<>(), ""),
				new findWordData("returns blank string when none are in letter set", "", "abcd", new ArrayList<>(), ""),
				new findWordData("returns blank string when all are excluded", "", "moanced", Arrays.asList("moan", "once", "acme", "need"), ""),
				new findWordData("returns blank string when not enough letters in set", "nee", "moanced", new ArrayList<>(), "")
		);
		
		TestDictionary dictCopy;
		try {
			dictCopy = new TestDictionary((TestDictionary)dict);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return;
		}
		
		
		for (var test : tests) {
			
			var actual = dictCopy.findWord(test.prefix, new LetterSet(test.letters), test.excludedWords);
			
			if (test.expectedWord != actual) {
				failTest(test.name, "expected to find word word \"%s\" , but found", test.expectedWord, actual);
			}
		}
	}
}
