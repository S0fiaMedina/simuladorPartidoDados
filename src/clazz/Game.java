package clazz;

import java.util.Scanner;

/**
 * Clase que representa un juego de dados entre dos jugadores.
 * Permite iniciar el juego, jugar rondas, decidir si continuar,
 * y mostrar el ganador final.
 */
public class Game {


    /** Primer jugador del juego */
    private Player player1;

    /** Segundo jugador del juego */
    private Player player2;

    /** Scanner para leer la entrada del usuario */
    private Scanner sc;

    /** Contador de rondas jugadas */
    private int roundsPlayed;

    /**
     * Constructor de la clase Game.
     * Inicializa el contador de rondas y el Scanner.
     */
    public Game() {
        this.roundsPlayed = 0;
        sc = new Scanner(System.in);
    }

    /**
     * Inicia el juego pidiendo los nombres de los jugadores
     * y creando los objetos Player correspondientes.
     */
    public void startGame() {
        System.out.println("-------- BIENVENIDO -----------");

        System.out.print(">> ¿Cuál es tu nombre?, Jugador 1: ");
        String name1 = sc.nextLine();

        System.out.print(">> ¿Cuál es tu nombre?, Jugador 2: ");
        String name2 = sc.nextLine();

        this.player1 = new Player(name1, 0, 0);
        this.player2 = new Player(name2, 0, 0);
    }

    /**
     * Juega una ronda: lanza los dados de ambos jugadores,
     * determina el ganador de la ronda y aumenta el contador de rondas.
     */
    public void playRound() {
        int player1Points = player1.throwDice();
        int player2Points = player2.throwDice();
        this.determineWinnerRound(player1Points, player2Points);
        roundsPlayed++;
    }

    /**
     * Determina el ganador de una ronda según los puntos obtenidos.
     * Actualiza la cantidad de rondas ganadas del jugador correspondiente.
     *
     * @param player1Points puntos obtenidos por el jugador 1 en la ronda
     * @param player2Points puntos obtenidos por el jugador 2 en la ronda
     */
    public void determineWinnerRound(int player1Points, int player2Points){
        if (player1Points > player2Points) {
            player1.winRound();
        } else if (player2Points > player1Points) {
            player2.winRound();
        } else {
            System.out.println("🤝 La ronda terminó en empate.");
        }
    }

    /**
     * Pregunta al usuario si desea jugar otra ronda.
     * Valida la entrada y solo acepta "S" o "N".
     *
     * @return true si el jugador desea continuar, false si desea parar
     */
    public boolean playNextRound() {
        boolean result = false;
        boolean valid = false;
        while (!valid) {
            System.out.println(">> ¿Deseas seguir jugando? (S/N)");
            String value = sc.nextLine().trim().toUpperCase();

            switch (value) {
                case "S":
                    result = true;
                    valid = true;
                    break;
                case "N":
                    result = false;
                    valid = true;
                    break;
                default:
                    System.out.println(">> Valor inválido, intente de nuevo.");
            }
        }
        return result;
    }

    /**
     * Muestra el resumen final del juego, incluyendo
     * el número total de rondas jugadas y el ganador final.
     */
    public void showFinalWinner() {
        System.out.println("\n=== RESULTADOS FINALES ===");
        System.out.println("\n=====> RONDAS JUGADAS: " +  this.roundsPlayed);

        if (player1.getWonRounds() > player2.getWonRounds()) {
            player1.winGame();
        } else if (player2.getWonRounds() > player1.getWonRounds()) {
            player2.winGame();
        } else {
            System.out.println("🤝 El juego terminó en empate.");
        }
    }


}
