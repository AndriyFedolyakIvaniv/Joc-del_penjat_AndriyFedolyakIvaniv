package penjat;

import java.util.Random;
import java.util.Scanner;

public class Penjat {

    public static void main(String[] args) {
        Penjat prog = new Penjat();
        final int MAX_ERRORS = 6;
        int errors = 0;
        boolean guanyat = false;

        Scanner teclado = new Scanner(System.in); 

        String paraulaAleatoria = prog.obtenirParaula();
        char[] estat = prog.inicialitzarEstat(paraulaAleatoria);

        while (!guanyat && errors < MAX_ERRORS) {

            // Mostrar estado actual de la palabra
            for (int i = 0; i < estat.length; i++) {
                System.out.print(estat[i] + " ");
            }
            System.out.println();

            // Mostrar dibujo del ahorcado
            prog.mostraNinot(errors);

            // Pedir letra
            char lletra = prog.demanarLletra(teclado);

            // Actualizar estado
            boolean trobat = prog.actualitzarEstat(estat, paraulaAleatoria, lletra);

            if (trobat) {
                System.out.println("Letra correcta!");
            } else {
                System.out.println("Letra incorrecta!");
                errors++;
            }

            // Comprobar si la palabra está completada
            guanyat = prog.paraulaCompletada(estat);
        }

        // Resultado final
        if (guanyat) {
            System.out.println("Felicidades! Has adivinado la palabra: " + paraulaAleatoria);
        } else {
            prog.mostraNinot(errors);
            System.out.println("Has perdido! La palabra era: " + paraulaAleatoria);
        }

    }

    public String obtenirParaula() {
        Random random = new Random();
        String[] paraules = {
            "hola", "cadira", "tisores", "riu", "fotografia", "escala",
            "llibre", "ordinador", "ratoli", "armari", "pati", "programa", "columna"
        };
        int numeroAleatori = random.nextInt(paraules.length);
        return paraules[numeroAleatori];
    }

    public void mostraNinot(int errors) {
        String[] DIBUIXOS = {
            """
       +---+
           |
           |
           |
          ===
    """,
            """
       +---+
       O   |
           |
           |
          ===
    """,
            """
       +---+
       O   |
       |   |
           |
          ===
    """,
            """
       +---+
       O   |
      /|   |
           |
          ===
    """,
            """
       +---+
       O   |
      /|\\  |
           |
          ===
    """,
            """
       +---+
       O   |
      /|\\  |
      /    |
          ===
    """,
            """
       +---+
       O   |
      /|\\  |
      / \\  |
          ===
    """
        };
        System.out.println(DIBUIXOS[errors]);
    }

    public char demanarLletra(Scanner teclado) {
        System.out.print("Introduce una letra: ");
        String entrada = teclado.nextLine();
  
        return entrada.charAt(0);
    }

    public char[] inicialitzarEstat(String paraulaAleatoria) {
        char[] estat = new char[paraulaAleatoria.length()];
        for (int i = 0; i < estat.length; i++) {
            estat[i] = '_';
        }
        return estat;
    }

    public boolean actualitzarEstat(char[] estat, String paraulaAleatoria, char lletra) {
        boolean trobat = false;
        for (int i = 0; i < paraulaAleatoria.length(); i++) {
            if (paraulaAleatoria.charAt(i) == lletra) {
                estat[i] = lletra;
                trobat = true;
            }
        }
        return trobat;
    }

    public boolean paraulaCompletada(char[] estat) {
        boolean guanyat = true;
        for (int i = 0; i < estat.length; i++) {
            if (estat[i] == '_') {
                guanyat = false;
            }
        }
        return guanyat;
    }
}
