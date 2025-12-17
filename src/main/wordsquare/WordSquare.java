package main.wordsquare;

import java.util.List;

public class WordSquare {

  public static void main(String[] args) {
    if (args.length < 2) {
      System.out.println("invalid args");
      System.out.println(String.join(" ", args));
      return;
    }
    
    // Process cmd args. first arg should be N, second should be the available letters.
    String nStr = args[0];
    int n = Integer.parseInt(nStr);
    
    String letters = args[1];
    LetterSet ls = new LetterSet(letters);
    System.out.printf("Running find word square with args %d, %s\n", n, letters);
    
    List<String> words;
    try {
		Dictionary dict = new Dictionary();
		dict.removeInvalidWords(n, ls);

    	WordSquareFinder wsf = new WordSquareFinder(n, ls, dict);
    	words = wsf.Search();
    } catch (Exception e) {
    	e.printStackTrace();
    	return;
    }
    
    System.out.println("=== word square ===");
    for (String w : words) {
    	System.out.println(w);
    }
  } 
}
