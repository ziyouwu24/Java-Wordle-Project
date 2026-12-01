package wordle.observers;

public class TestObserver implements Observer{
    private boolean guessesMaxed = false;
    private int invalidGuesses = 0;
    private int validGuesses = 0;

    public void notifyEvent(GameEvent gameEvent, String eventMessage) {
        switch (gameEvent) {
            case MAX_GUESSES:
                guessesMaxed = true;
                break;
            case INVALID_GUESS:
                invalidGuesses++;
                break;
            case VALID_GUESS:
                validGuesses++;
                break;
            default:
                break;
        }

        System.out.println(eventMessage);
    }

    public boolean guessesMaxed() {
        return guessesMaxed;
    }

    public int invalidGuesses() {
        return invalidGuesses;
    }

    public int validGuesses() {
        return validGuesses;
    }
}
