package main.wordsquare;

import java.util.ArrayList;
import java.util.List;

/**
 * LetterSet is a class representing a set of letters that can be used during the word square search.
 * 
 */
public class LetterSet {
	private List<Character> set;
	
	/**
	 * 
	 * @param s The letters which will be included in the set.
	 */
	public LetterSet(String s) {
		set = new ArrayList<Character>();
		
		for (char c : s.toCharArray()) {
    		set.add(c);
    	}
	}
	
	/**
	 * clones a LetterSet object
	 * @param ls A LetterSet object to copy
	 */
	public LetterSet(LetterSet ls) {
		this.set = new ArrayList<>(ls.set);
	}
	
	/**
	 * remove(String w) removes all letters from w from this letter set.
	 * @param w the letters to remove from this set.
	 */
	public void remove(String w) {
		for (char c : w.toCharArray()) {
    		int i = set.indexOf(c);
    		set.remove(i);
    	}
	}
	
	/**
	 * without(String w) creates a new letter set without w.
	 * @param w The letters to remove from this set.
	 * @return A clone of this letter set with w removed.
	 */
	public LetterSet without(String w) {
		LetterSet ls = new LetterSet(this);
		ls.remove(w);
		return ls;
	}
	
	/**
	 * size() returns the length of this LetterSet.
	 * @return the length of this LetterSet.
	 */
	public int size() {
		return set.size();
	}
	
	/**
	 * 
	 * @param c
	 * @return true if this LetterSet includes c
	 */
	public boolean has(char c) {
		return set.indexOf(c) != -1;
	}
	
	/**
	 * has(String c) returns true if this LetterSet includes c, if you need to test against a string of length > 1 use hasAll()
	 * @param c The string to check against, if it is longer than 1 character it will throw an exception.
	 * @return true if c is in this letter set, false otherwise.
	 * @throws Exception
	 */
	public boolean has(String c) throws Exception {
		if (c.length() > 1) {
			throw new Exception("length of c cannot be >1");
		}
		
		return set.indexOf(c.toCharArray()[0]) != -1;
	}
	
	/**
	 * hasAll(String str) checks if every character of str is in this LetterSet.
	 * @param str
	 * @return true if all letters of str are in this letter set.
	 */
	public boolean hasAll(String str) {
		for (char c : str.toCharArray()) {
			if (!has(c)) {
				return false;
			}
		}
		
		return true;
	}
	
	/**
	 * Returns the underlying set of this class.
	 * @return
	 */
	public List<Character> getSet() {
		return set;
	}
	
	/**
	 * Returns a string representation of this LetterSet.
	 */
	public String toString() {
		String s = "";
		for (char c : set) {
			s += Character.toString(c);
		}
		return s;
	}
}
