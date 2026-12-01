package wordle;

import java.util.Scanner;

import wordle.observers.EventBus;
import wordle.observers.GameEvent;
import wordle.observers.Observer;

public class TerminalPlayer implements Observer{
    private static String welcomeString = "Welcome to Wordle! Enter a word to play:";

    private Scanner scanner;
    private Game game;
    private boolean gameOver = false;

    public TerminalPlayer(Scanner scanner, Game game) {
        EventBus.getInstance().register(this);

        this.scanner = scanner;
        this.game = game;
    }

    public void play() {
        System.out.println(welcomeString);

        while(!gameOver) {
            String guess = scanner.nextLine();
            game.submitGuess(guess);
        }
    }

    @Override
    public void notifyEvent(GameEvent gameEvent, String eventMessage) {
        if(gameEvent == GameEvent.GAME_ENDED) {
            gameOver = true;
        }

        System.out.println(eventMessage);
    }
}
