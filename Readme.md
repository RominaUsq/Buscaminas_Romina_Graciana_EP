# 💣 Buscaminas Básico en Consola (Java)

Este repositorio contiene una implementación sencilla y funcional del clásico juego **Buscaminas**, desarrollado en Java para ejecutarse en la consola. El proyecto está diseñado con una estructura clara y lógica, separando las responsabilidades en diferentes clases.

## Estructura del Código

El proyecto se compone de tres clases principales que trabajan en conjunto para dar vida al juego:

1.  **`Main.java`**: Es el punto de entrada de la aplicación. Su única responsabilidad es configurar los parámetros del juego (tamaño del tablero y número de minas) e iniciar una nueva partida.
2.  **`Juego.java`**: Actúa como el controlador principal. Gestiona el bucle del juego, la interacción con el usuario (pide coordenadas), muestra el tablero en la consola y determina cuándo el juego termina (por victoria o derrota).
3.  **`Tablero.java`**: Representa la lógica y el estado del tablero. Se encarga de crear el tablero, colocar las minas de forma aleatoria, calcular los números de las casillas adyacentes y gestionar la revelación de las casillas.

---

##  Cómo Compilar y Ejecutar

Para jugar, solo necesitas tener el **JDK (Java Development Kit)** instalado en tu sistema.

1.  **Guarda los archivos:** Asegúrate de que los tres archivos (`Main.java`, `Juego.java`, `Tablero.java`) estén en la misma carpeta.

2.  **Abre una terminal o línea de comandos** en esa carpeta.

3.  **Compila los archivos Java:**
    ```bash
    javac *.java
    ```
    Este comando compilará todos los archivos `.java` y generará los archivos `.class` correspondientes.

4.  **Ejecuta el juego:**
    ```bash
    java Main
    ```
    Esto iniciará el juego en tu consola. ¡Ya puedes jugar!

---

##  Código Fuente del Proyecto

A continuación se muestra el código completo de cada una de las clases.

### `Main.java`
Esta clase inicia el juego con una configuración predefinida (tablero de 8x8 con 10 minas).

```java
public class Main {

    public static void main(String[] args) {
        // --- Configuración del Juego ---
        // Puedes cambiar estos valores para ajustar la dificultad
        final int FILAS = 8;
        final int COLUMNAS = 8;
        final int MINAS = 10;
        
        System.out.println("Iniciando Buscaminas...");
        
        // Creamos una instancia del juego y lo iniciamos
        Juego buscaminas = new Juego(FILAS, COLUMNAS, MINAS);
        buscaminas.iniciar();
    }
}
```

### `Juego.java`
Controla el flujo de la partida, la entrada del usuario y la visualización del tablero.

```java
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
                return;
            }

            char resultado = tablero.revelarCasilla(fila, columna);
            
            if (resultado == '*') {
                juegoTerminado = true;
                jugadorHaGanado = false;
            } else if (tablero.verificarVictoria()) {
                juegoTerminado = true;
                jugadorHaGanado = true;
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Debes introducir un número entero. Inténtalo de nuevo.");
            scanner.next(); // Limpia el buffer del scanner
        }
    }
    
    /**
     * Imprime en la consola el estado actual de un tablero.
     */
    private void imprimirTablero(char[][] tableroActual) {
        System.out.println("\n--- BUSCAMINAS ---");
        System.out.print("  ");
        for (int j = 0; j < tablero.getColumnas(); j++) {
            System.out.print(j + " ");
        }
        System.out.println();
        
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
```

### `Tablero.java`
Contiene toda la lógica interna del tablero, incluyendo la generación de minas y la revelación de casillas.

```java
import java.util.Random;

public class Tablero {

    private final int filas;
    private final int columnas;
    private final int numMinas;

    private final char[][] tableroSolucion;
    private final char[][] tableroJugador;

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

    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
    public char[][] getTableroJugador() { return tableroJugador; }
    public char[][] getTableroSolucion() { return tableroSolucion; }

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

    public char revelarCasilla(int fila, int col) {
        if (tableroJugador[fila][col] == '-') { 
            char contenido = tableroSolucion[fila][col];
            tableroJugador[fila][col] = contenido;
            
            if (contenido == ' ') {
                revelarCasillasVaciasAdyacentes(fila, col);
            }
            return contenido;
        }
        return tableroJugador[fila][col];
    }

    private void revelarCasillasVaciasAdyacentes(int fila, int col) {
        for (int i = fila - 1; i <= fila + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if (i >= 0 && i < filas && j >= 0 && j < columnas) {
                    if (tableroJugador[i][j] == '-') {
                        revelarCasilla(i, j);
                    }
                }
            }
        }
    }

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