// Angela Orcera Ruiz - 1º de DAW

import java.util.Scanner;

public class Ejercicio1 {

    // Paso cada cifra del número a palotes y separo las cifras con un guion.
    public static String convierteEnPalotes(int n) {
        String numero = String.valueOf(Math.abs(n));
        String resultado = "";

        // Recorro el número cifra a cifra.
        for (int i = 0; i < numero.length(); i++) {
            int digito = numero.charAt(i) - '0';

            // Escribo tantos palotes como indique la cifra.
            for (int j = 0; j < digito; j++) {
                resultado += "|";
            }

            // Pongo el guion entre una cifra y la siguiente.
            if (i < numero.length() - 1) {
                resultado += "-";
            }
        }
        return resultado;
    }

    // Pido un número y enseño su versión en palotes.
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número entero: ");
        int n = teclado.nextInt();

        System.out.println("En palotes: " + convierteEnPalotes(n));

        teclado.close();
    }
}