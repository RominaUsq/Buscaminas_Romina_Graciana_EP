import java.util.Random;

public class Tablero {

    private final int filas;
    private final int columnas;
    private final int numMinas;

    private final char[][] tableroSolucion;
    private final char[][] tableroJugador;

    // Constructor: prepara el tablero para el juego
    public Tablero(int filas, int columnas, int numMinas) {
        this.filas = filas;
        this.columnas = columnas;
        this.numMinas = numMinas;
        this.tableroSolucion = new char[filas][columnas];
        this.tableroJugador = new char[filas][columnas];

        inicializarTableros();
        colocarMinas();
        calcularNumeros();
    }

    // --- Métodos de acceso (Getters) ---
    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
    public char[][] getTableroJugador() { return tableroJugador; }
    public char[][] getTableroSolucion() { return tableroSolucion; }

    // --- Métodos privados de inicialización ---
    private void inicializarTableros() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                tableroJugador[i][j] = '-';
                tableroSolucion[i][j] = ' ';
            }
        }
    }

    private void colocarMinas() {
        Random random = new Random();
        int minasColocadas = 0;
        while (minasColocadas < numMinas) {
            int fila = random.nextInt(filas);
            int columna = random.nextInt(columnas);
            if (tableroSolucion[fila][columna] != '*') {
                tableroSolucion[fila][columna] = '*';
                minasColocadas++;
            }
        }
    }
    
    private void calcularNumeros() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (tableroSolucion[i][j] != '*') {
                    int minasAdyacentes = contarMinasAdyacentes(i, j);
                    if (minasAdyacentes > 0) {
                        tableroSolucion[i][j] = (char) (minasAdyacentes + '0');
                    }
                }
            }
        }
    }

    private int contarMinasAdyacentes(int fila, int col) {
        int contador = 0;
        for (int i = fila - 1; i <= fila + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if (i >= 0 && i < filas && j >= 0 && j < columnas && tableroSolucion[i][j] == '*') {
                    contador++;
                }
            }
        }
        return contador;
    }

    // --- Métodos públicos de interacción ---

    /**
     * Revela una casilla y devuelve su contenido.
     * Si es una casilla vacía, llama a la revelación recursiva.
     * @return El carácter de la casilla revelada ('*', ' ', '1', '2', etc.).
     */
    public char revelarCasilla(int fila, int col) {
        if (tableroJugador[fila][col] == '-') { // Solo revela si está oculta
            char contenido = tableroSolucion[fila][col];
            tableroJugador[fila][col] = contenido;
            
            // Si es una casilla vacía, se expande
            if (contenido == ' ') {
                revelarCasillasVaciasAdyacentes(fila, col);
            }
            return contenido;
        }
        return tableroJugador[fila][col]; // Devuelve lo que ya estaba visible
    }

    /**
     * Método recursivo para el efecto "cascada" al descubrir una casilla vacía.
     */
    private void revelarCasillasVaciasAdyacentes(int fila, int col) {
        for (int i = fila - 1; i <= fila + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                // Comprobar que no se sale de los límites del tablero
                if (i >= 0 && i < filas && j >= 0 && j < columnas) {
                    // Si la casilla vecina no ha sido revelada, la revelamos
                    if (tableroJugador[i][j] == '-') {
                        revelarCasilla(i, j);
                    }
                }
            }
        }
    }

    /**
     * Comprueba si se ha cumplido la condición de victoria.
     * @return true si el jugador ha ganado, false en caso contrario.
     */
    public boolean verificarVictoria() {
        int casillasOcultas = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (tableroJugador[i][j] == '-') {
                    casillasOcultas++;
                }
            }
        }
        return casillasOcultas == numMinas;
    }
}