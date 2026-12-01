import java.util.Scanner;

import wordle.Game;
import wordle.TerminalPlayer;
import wordle.boards.BoardFactory;

public class Main {
    public static void main(String[] args) {
        BoardFactory boardFactory = new BoardFactory();
        Scanner scanner = new Scanner(System.in);
        Game game = Game.getBuilder(boardFactory)
            .build();
        
        TerminalPlayer player = new TerminalPlayer(scanner, game);
        player.play();
    }
}
