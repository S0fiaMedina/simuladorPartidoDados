package clazz;

/**
 * Clase que representa a un jugador en el juego de dados.
 * Cada jugador tiene un nombre, un puntaje total y un contador de rondas ganadas.
 */
public class Player {

    /** Nombre del jugador (inmutable) */
    private final String playerName;

    /** Puntos totales acumulados por el jugador */
    private int totalPoints;

    /** Cantidad de rondas ganadas por el jugador */
    private int wonRounds;

    /**
     * Constructor de la clase Player.
     * Inicializa el nombre del jugador y establece puntos y rondas en 0.
     *
     * @param playerName nombre del jugador
     * @param totalPoints (opcional) puntos iniciales (se ignoran y se inicializan a 0)
     * @param wonRounds (opcional) rondas iniciales (se ignoran y se inicializan a 0)
     */
    public Player(String playerName, int totalPoints, int wonRounds) {
        this.playerName = playerName;
        this.totalPoints = 0;
        this.wonRounds = 0;
    }

    /**
     * Registra que el jugador ganó una ronda.
     * Incrementa el contador de rondas ganadas y muestra un mensaje por consola.
     */
    public void winRound(){
        System.out.println(">> El jugador " + playerName + " ha ganado la ronda.");
        this.wonRounds += 1;
    }

    /**
     * Simula el lanzamiento de dos dados por el jugador.
     * Calcula los puntos obtenidos, los suma al total acumulado,
     * y muestra los resultados por consola.
     *
     * @return puntos obtenidos en esta tirada
     */
    public int throwDice(){
        System.out.println(playerName + " va a arrojar sus dados!");
        int dice1 = (int)(Math.random() * 6) + 1;
        int dice2 = (int)(Math.random() * 6) + 1;
        int wonPoints = dice1 + dice2;
        this.totalPoints += wonPoints;
        System.out.println(playerName + " obtuvo " + wonPoints);
        return wonPoints;
    }

    /**
     * Muestra un mensaje indicando que el jugador ha ganado el juego,
     * incluyendo puntos totales y rondas ganadas.
     */
    public void winGame(){
        String message = """
                El jugador %s ha ganado el juego. !!
                -------------------------
                PUNTOS TOTALES: %s ,
                RONDAS GANADAS: %s
                -------------------------
                """.formatted(playerName, totalPoints, wonRounds);
        System.out.printf(message);
    }

    /**
     * Obtiene la cantidad de rondas ganadas por el jugador.
     *
     * @return número de rondas ganadas
     */
    public int getWonRounds(){
        return this.wonRounds;
    }

    /**
     * Obtiene el nombre del jugador.
     *
     * @return nombre del jugador
     */
    public String getName() {
        return this.playerName;
    }

    /**
     * Obtiene los puntos totales acumulados por el jugador.
     *
     * @return puntos totales
     */
    public int getTotalPoints() {
        return this.totalPoints;
    }

}
