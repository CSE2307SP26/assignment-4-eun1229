package test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {
	private SpellChecker s;

	@Before
  public void setup() {
    this.s = new SpellChecker();
  }

	@Test
	void knownWordCount() {
		int knownWordCount = s.getNumberOfWords();
		assertEquals(0, knownWordCount);
	}

	void numWordsUpByOne() {
		int knownWordCountEmpty = s.getNumberOfWords();

		s.addKnownWord("test");
		int knownWordCountWordAdded = s.getNumberOfWords();

		assertEquals(knownWordCountEmpty + 1, knownWordCountWordAdded);
	}

	void numWordsUnchanged() {
		s.addKnownWord("test");
		int knownWordCountInitial = s.getNumberOfWords();

		s.addKnownWord("test");
		int knownWordCountAfter = s.getNumberOfWords();

		assertEquals(knownWordCountInitial, knownWordCountAfter);
	}

	void properlySpelled() {
		s.addKnownWord("test");
		Boolean properlySpelled = s.checkProperlySpelled("test");
		assertTrue(properlySpelled);
	}

	void improperlySpelled() {
		s.addKnownWord("test");
		Boolean properlySpelled = s.checkProperlySpelled("tsst");
		assertFalse(properlySpelled);
	}

	void ignoresCase() {
		s.addKnownWord("cat");
		Boolean properlySpelled = s.checkProperlySpelled("CAt");
		assertTrue(properlySpelled);
	}

	void suggestWord() {
		String correctString = "bank";
		s.addKnownWord(correctString);
		String suggestedWord = s.suggestWord("bamk");
		assertEquals(correctString, suggestedWord);
	}

	void suggestCorectlySpelledWord() {
		String correctString = "bank";
		s.addKnownWord(correctString);
		String suggestedWord = s.suggestWord(correctString);
		assertEquals(correctString, suggestedWord);
	}

	void checkBodyOfText() {
		s.addKnownWord("cat");
		s.addKnownWord("dog");
		s.addKnownWord("lizard");
		s.addKnownWord("map");

		String improperBody = "cat dig lizard mip";
		List<String> improperWordsInBody = s.checkBodyOfText(improperBody);
		List<String> expectedImproperWords = new Arrays.asList("dig", "mip");

		assertArrayEquals(expectedImproperWords.toArray(), improperWordsInBody.toArray()); // https://stackoverflow.com/questions/3236880/assert-equals-between-2-lists-in-junit
	}

	void suggestMultipleWords() {
		s.addKnownWord("bank");
		s.addKnownWord("band");

		List<String> suggestedWords = s.getAllSuggestedWords("banm"); 
		List<String> expectedSuggestedWords = new Arrays.asList("bank", "band");
		assertArrayEquals(expectedSuggestedWords.toArray(), suggestedWords.toArray());
	}


}
