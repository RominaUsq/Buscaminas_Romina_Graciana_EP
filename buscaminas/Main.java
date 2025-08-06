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