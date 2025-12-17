package test.wordsquare;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.wordsquare.Dictionary;
import main.wordsquare.LetterSet;

class LetterSetTest {
	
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
	void testRemove() {
		class removeTestData {
			public String name;
			public String set;
			public String input;
			public String expectedSet;
			public int expectedLength;
			public removeTestData(String name, String set, String input, String expectedSet, int expectedLength) {
				this.name = name;
				this.set = set;
				this.input = input;
				this.expectedSet = expectedSet;
				this.expectedLength = expectedLength;
			}
		};
		List<removeTestData> tests = Arrays.asList(
			new removeTestData("correctly removes single letter", "abcde", "a", "bcde", 4),
			new removeTestData("correctly removes single letter", "abcde", "a", "bcde", 4),
			new removeTestData("correctly removes some letters", "abcde", "abc", "de", 2),
			new removeTestData("only removes single letter", "aabcde", "a", "abcde", 5)
		);
		
		for (var test : tests) {
			LetterSet set = new LetterSet(test.set);
			
			set.remove(test.input);
			
			if (set.size() != test.expectedLength) {
				failTest(test.name, "expected set.size()=%d, actual=%d", test.expectedLength, set.size());
			}
			
			if (set.toString().compareTo(test.expectedSet) != 0) {
				failTest(test.name, "expected set.toString()=%s, actual=%s", test.expectedSet, set.toString());
			}
		}
	}
	
	@Test
	void testRemoveFailures() {
		class removeFailuresTestData {
			public String name;
			public String set;
			public String input;
			public removeFailuresTestData(String name, String set, String input) {
				this.name = name;
				this.set = set;
				this.input = input;
			}
		};
		List<removeFailuresTestData> tests = Arrays.asList(
				new removeFailuresTestData("fails when removing letter not in set", "abcde", "f"),
				new removeFailuresTestData("fails when removing extra letter in set", "abcde", "aa"),
				new removeFailuresTestData("fails set is empty", "", "a")
		);
		
		for (var test : tests) {
			LetterSet set = new LetterSet(test.set);
			
			try {
				set.remove(test.input);
			} catch (Exception e) {
				continue;
			}
			failTest(test.name, "expected LetterSet(%s).remove(%s) to throw an exception.", test.set, test.input);		
		}
	}
	
	@Test
	void testWithout() {
		class removeTestData {
			public String name;
			public String set;
			public String input;
			public String expectedSet;
			public int expectedLength;
			public removeTestData(String name, String set, String input, String expectedSet, int expectedLength) {
				this.name = name;
				this.set = set;
				this.input = input;
				this.expectedSet = expectedSet;
				this.expectedLength = expectedLength;
			}
		};
		List<removeTestData> tests = Arrays.asList(
			new removeTestData("correctly removes single letter", "abcde", "a", "bcde", 4),
			new removeTestData("correctly removes single letter", "abcde", "a", "bcde", 4),
			new removeTestData("correctly removes some letters", "abcde", "abc", "de", 2),
			new removeTestData("only removes single letter", "aabcde", "a", "abcde", 5)
		);
		
		for (var test : tests) {
			LetterSet set = new LetterSet(test.set);
			
			var actual = set.without(test.input);
			
			if (actual.size() != test.expectedLength) {
				failTest(test.name, "expected set.size()=%d, actual=%d", test.expectedLength, actual.size());
			}
			
			if (actual.toString().compareTo(test.expectedSet) != 0) {
				failTest(test.name, "expected set.toString()=%s, actual=%s", test.expectedSet, actual.toString());
			}
		}
	}
	
	@Test
	void testWithoutFailures() {
		class removeFailuresTestData {
			public String name;
			public String set;
			public String input;
			public removeFailuresTestData(String name, String set, String input) {
				this.name = name;
				this.set = set;
				this.input = input;
			}
		};
		List<removeFailuresTestData> tests = Arrays.asList(
				new removeFailuresTestData("fails when removing letter not in set", "abcde", "f"),
				new removeFailuresTestData("fails when removing extra letter in set", "abcde", "aa"),
				new removeFailuresTestData("fails set is empty", "", "a")
		);
		
		for (var test : tests) {
			LetterSet set = new LetterSet(test.set);
			
			try {
				set.without(test.input);
			} catch (Exception e) {
				continue;
			}
			failTest(test.name, "expected LetterSet(%s).remove(%s) to throw an exception.", test.set, test.input);		
		}
	}
	
	@Test
	void testSize() {
		class sizeTestData {
			public String name;
			public String set;
			public int expectedLength;
			public sizeTestData(String name, String set, int expectedLength) {
				this.name = name;
				this.set = set;
				this.expectedLength = expectedLength;
			}
		};
		List<sizeTestData> tests = Arrays.asList(
				new sizeTestData("correctly counts every letter", "abcde", 5),
				new sizeTestData("correctly counts duplicate letters", "aabbccddee", 10)
		);
		
		for (var test : tests) {
			LetterSet set = new LetterSet(test.set);
			
			var actual = set.size();
			
			if (actual != test.expectedLength) {
				failTest(test.name, "expected set.size()=%d, actual=%d", test.expectedLength, actual);
			}
		}
	}
	
	
	@Test
	void testHas() {
		class hasTestData {
			public String name;
			public String set;
			public String input;
			public boolean expected;
			public hasTestData(String name, String set, String input, boolean expected) {
				this.name = name;
				this.set = set;
				this.input = input;
				this.expected = expected;
			}
		};
		List<hasTestData> tests = Arrays.asList(
				new hasTestData("correctly returns if letter preset", "abcde", "a", true),
				new hasTestData("correctly returns if letter not preset", "abcde", "f", false)
		);
		
		for (var test : tests) {
			LetterSet set = new LetterSet(test.set);
			
			try {
				var actual = set.has(test.input);
				
				if (actual != test.expected) {
					failTest(test.name, "expected set.has(%s)=%d, actual=%d", test.input, test.expected, actual);
				}
			} catch (Exception e) {
				failTest(test.name, "set.has(%s) threw exception %s", test.input, e);
			}
		}
	}
	
	@Test
	void testHasFailures() {
		class hasFailuresTestData {
			public String name;
			public String set;
			public String input;
			public hasFailuresTestData(String name, String set, String input) {
				this.name = name;
				this.set = set;
				this.input = input;
			}
		};
		List<hasFailuresTestData> tests = Arrays.asList(
				new hasFailuresTestData("correctly failes if >1 character in input", "abcde", "abc")
		);
		
		for (var test : tests) {
			LetterSet set = new LetterSet(test.set);
			
			try {
				var actual = set.has(test.input);
			} catch (Exception e) {
				continue;
			}
			failTest(test.name, "set.has(%s) did not throw exception", test.input);
		}
	}
	
	@Test
	void testHasAll() {
		class hasTestData {
			public String name;
			public String set;
			public String input;
			public boolean expected;
			public hasTestData(String name, String set, String input, boolean expected) {
				this.name = name;
				this.set = set;
				this.input = input;
				this.expected = expected;
			}
		};
		List<hasTestData> tests = Arrays.asList(
				new hasTestData("correctly returns if letter preset", "abcde", "abc", true),
				new hasTestData("correctly returns if some letters not preset", "abcde", "fed", false),
				new hasTestData("correctly returns if no letters preset", "abcde", "f", false)
		);
		
		for (var test : tests) {
			LetterSet set = new LetterSet(test.set);
			
			try {
				var actual = set.hasAll(test.input);
				
				if (actual != test.expected) {
					failTest(test.name, "expected set.has(%s)=%d, actual=%d", test.input, test.expected, actual);
				}
			} catch (Exception e) {
				failTest(test.name, "set.has(%s) threw exception %s", test.input, e);
			}
		}
	}
}
