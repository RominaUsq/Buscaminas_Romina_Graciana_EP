import java.util.InputMismatchException;
import java.util.Scanner;

public class Juego {

    private final Tablero tablero;
    private final Scanner scanner;
    private boolean juegoTerminado;
    private boolean jugadorHaGanado;

    public Juego(int filas, int columnas, int numMinas) {
        this.tablero = new Tablero(filas, columnas, numMinas);
        this.scanner = new Scanner(System.in);
        this.juegoTerminado = false;
        this.jugadorHaGanado = false;
    }

    /**
     * Inicia y controla el bucle principal del juego.
     */
    public void iniciar() {
        while (!juegoTerminado) {
            imprimirTablero(tablero.getTableroJugador());
            pedirJugada();
            // La lógica de victoria/derrota se maneja dentro de pedirJugada()
        }
        
        imprimirTablero(tablero.getTableroSolucion());
        if (jugadorHaGanado) {
            System.out.println("¡FELICIDADES! ¡Has ganado el juego!");
        } else {
            System.out.println("¡BOOM! Has pisado una mina. Fin del juego.");
        }
        scanner.close();
    }

    /**
     * Pide coordenadas al jugador y actualiza el estado del juego.
     */
    private void pedirJugada() {
        try {
            System.out.print("Introduce la fila: ");
            int fila = scanner.nextInt();
            System.out.print("Introduce la columna: ");
            int columna = scanner.nextInt();

            if (fila < 0 || fila >= tablero.getFilas() || columna < 0 || columna >= tablero.getColumnas()) {
                System.out.println("Coordenadas fuera del tablero. Inténtalo de nuevo.");
                return; // Vuelve a pedir jugada sin terminar el juego
            }

            char resultado = tablero.revelarCasilla(fila, columna);
            
            if (resultado == '*') {
                juegoTerminado = true; // El jugador pierde
                jugadorHaGanado = false;
            } else if (tablero.verificarVictoria()) {
                juegoTerminado = true;
                jugadorHaGanado = true;
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Debes introducir un número entero. Inténtalo de nuevo.");
            scanner.next(); // Limpia el buffer del scanner para evitar un bucle infinito
        }
    }
    
    /**
     * Imprime en la consola el estado actual de un tablero.
     */
    private void imprimirTablero(char[][] tableroActual) {
        System.out.println("\n--- BUSCAMINAS ---");
        // Imprimir coordenadas de columnas
        System.out.print("  ");
        for (int j = 0; j < tablero.getColumnas(); j++) {
            System.out.print(j + " ");
        }
        System.out.println();
        
        // Imprimir filas con sus coordenadas
        for (int i = 0; i < tablero.getFilas(); i++) {
            System.out.print(i + " ");
            for (int j = 0; j < tablero.getColumnas(); j++) {
                System.out.print(tableroActual[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("--------------------");
    }
}