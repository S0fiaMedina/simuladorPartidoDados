import clazz.Game;
import clazz.Player;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        boolean continueGame = true;
        Game game = new Game();
        game.startGame();
        do {
            game.playRound();
            continueGame = game.playNextRound();

        }while(continueGame);
        game.showFinalWinner();


    }





}