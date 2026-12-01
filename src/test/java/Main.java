import java.util.Scanner;

import wordle.Game;
import wordle.Gamemode;
import wordle.TerminalPlayer;
import wordle.boards.BoardFactory;

public class Main {
    public static void main(String[] args) {
        BoardFactory boardFactory = new BoardFactory();
        Scanner scanner = new Scanner(System.in);
        Game game = Game.getBuilder(boardFactory)
            .setLettersPerWord(5)
            .setTotalGuesses(6)
            .setGamemode(Gamemode.NORMAL)
            .build();
        
        TerminalPlayer player = new TerminalPlayer(scanner, game);
        player.play();
    }
}
