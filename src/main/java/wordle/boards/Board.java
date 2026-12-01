package wordle.boards;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import wordle.Gamemode;
import wordle.observers.EventBus;
import wordle.observers.GameEvent;

public abstract class Board {
    public static final int ALPHABET_RANGE = 26;

    public static final int DEFAULT_TOTAL_GUESSES = 6;
    public static final int DEFAULT_LETTERS_PER_WORD = 5;
    public static final Gamemode DEFAULT_GAMEMODE = Gamemode.NORMAL;

    private static final String INVALID_GUESS_MESSAGE = "Your guess is invalid. Please try again.";
    private static final String MAX_GUESS_MESSAGE = "Too many guesses.";
    private static final String GAME_ENDED_MESSAGE = "Game over.";

    private static final String ANSI_RESET = "\u001B[0m";

    private static final Map<CharacterState, String> COLOR_MAP = Map.of(
        CharacterState.CORRECT_SPOT, "\u001B[30;42m",  // black text on green
        CharacterState.WRONG_SPOT,   "\u001B[30;43m",  // black text on yellow
        CharacterState.DOESNT_EXIST, "\u001B[97;100m"  // white text on gray
    );

    private final String targetWord;
    private final int totalGuesses;
    private final int lettersPerWord;
    private final List<String> validWords;
    private final List<String> guesses = new ArrayList<>();

    public Board(String targetWord, List<String> validWords, int totalGuesses, int lettersPerWord) {
        this.targetWord = targetWord.toUpperCase();
        this.validWords = validWords;
        this.totalGuesses = totalGuesses;
        this.lettersPerWord = lettersPerWord;
    }

    public final void addGuess(String guess) {
        if(guess == null) {
            EventBus.getInstance().newEvent(GameEvent.INVALID_GUESS, INVALID_GUESS_MESSAGE);
            return;
        }

        if(guesses.size() >= totalGuesses) {
            EventBus.getInstance().newEvent(GameEvent.MAX_GUESSES, MAX_GUESS_MESSAGE);
            return;
        }

        String cleanedGuess = guess.toUpperCase();

        if(isValid(cleanedGuess)) {
            EventBus.getInstance().newEvent(GameEvent.VALID_GUESS, colorGuess(cleanedGuess));
            guesses.add(cleanedGuess); 

            if(guesses.size() >= totalGuesses || cleanedGuess.equals(targetWord)) {
                String gameEndedMessage = GAME_ENDED_MESSAGE + " the word was " + targetWord;

                EventBus.getInstance().newEvent(GameEvent.GAME_ENDED, gameEndedMessage);
            }
        }else{
            EventBus.getInstance().newEvent(GameEvent.INVALID_GUESS, INVALID_GUESS_MESSAGE);
        }
    }

    protected final List<String> getGuesses() {
        return guesses;
    }

    protected boolean inWordList(String guess) {
        return validWords.contains(guess);
    }

    protected boolean lettersPerWordMatch(String guess) {
        return guess.length() == lettersPerWord;
    }

    protected boolean onlyAlphabet(String guess) {
        return guess.matches("[a-zA-Z]+");
    }

    protected abstract boolean isValid(String guess);

    protected final CharacterState[] evaluateGuess(String guess) {
        int len = guess.length();
        CharacterState[] results = new CharacterState[len];
        int[] remaining = new int[ALPHABET_RANGE];

        for (int i = 0; i < len; i++) {
            char guessChar = guess.charAt(i);
            char targetChar = targetWord.charAt(i);

            if (guessChar == targetChar) {
                results[i] = CharacterState.CORRECT_SPOT;
            } else {
                remaining[targetChar - 'A']++;
            }
        }

        for (int i = 0; i < len; i++) {
            if (results[i] == null) {
                int remainingIndex = guess.charAt(i) - 'A';
                if (remaining[remainingIndex] > 0) {
                    results[i] = CharacterState.WRONG_SPOT;
                    remaining[remainingIndex]--;
                } else {
                    results[i] = CharacterState.DOESNT_EXIST;
                }
            }
        }

        return results;
    }

    private String colorGuess(String guess) {
        CharacterState[] results = evaluateGuess(guess);
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < guess.length(); i++) {
            sb.append(COLOR_MAP.get(results[i]))
            .append(guess.charAt(i))
            .append(ANSI_RESET);
        }

        return sb.toString();
    }
}