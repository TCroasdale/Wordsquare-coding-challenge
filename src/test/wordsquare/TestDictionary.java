package test.wordsquare;

import java.util.ArrayList;
import java.util.Arrays;

import main.wordsquare.Dictionary;

public class TestDictionary extends Dictionary {

	public TestDictionary() throws Exception {
		this.words = Arrays.asList("moan", "once", "acme", "need",
				"feast", "earth", "armor", "stone", "threw",
				"heart", "ember", "above", "revue", "trees",
				"bravado", "renamed", "analogy", "valuers", "amoebas", "degrade", "odyssey");
	}
	
	public TestDictionary(TestDictionary t) throws Exception{
		this.words = new ArrayList<>(t.words);
	}

}
