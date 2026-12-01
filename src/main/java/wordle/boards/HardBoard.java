package wordle.boards;

import java.util.List;

public class HardBoard extends Board {
    public HardBoard(String targetWord, List<String> validWords, int totalGuesses, int lettersPerWord) {
        super(targetWord, validWords, totalGuesses, lettersPerWord);
    }

    @Override
    protected boolean isValid(String guess) {
        if(!inWordList(guess) || !lettersPerWordMatch(guess) || !onlyAlphabet(guess)) {
            return false;
        }

        int[] guessCounts = countLetters(guess);

        for(String previous : getGuesses()) {
            CharacterState[] states = evaluateGuess(previous);
            int[] required = new int[ALPHABET_RANGE];

            for(int i = 0; i < states.length; i++) {
                char previousChar = previous.charAt(i);

                if(states[i] == CharacterState.CORRECT_SPOT) {
                    if(guess.charAt(i) != previousChar) {
                        return false;
                    }
                    required[previousChar - 'A']++;
                } else if(states[i] == CharacterState.WRONG_SPOT) {
                    required[previousChar - 'A']++;
                }
            }

            for(int c = 0; c < ALPHABET_RANGE; c++) {
                if(guessCounts[c] < required[c]) {
                    return false;
                }
            }
        }

        return true;
    }

    private int[] countLetters(String word) {
        int[] counts = new int[ALPHABET_RANGE];
        for(char c : word.toCharArray()) {
            counts[c - 'A']++;
        }
        return counts;
    }
}