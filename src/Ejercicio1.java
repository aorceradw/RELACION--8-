import java.util.Scanner;

public class Ejercicio1 {

    public static String convierteEnPalotes(int n) {
        String numero = String.valueOf(Math.abs(n));
        String resultado = "";

        for (int i = 0; i < numero.length(); i++) {
            int digito = numero.charAt(i) - '0';

            for (int j = 0; j < digito; j++) {
                resultado += "|";
            }

        
            if (i < numero.length() - 1) {
                resultado += "-";
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número entero: ");
        int n = teclado.nextInt();

        System.out.println("En palotes: " + convierteEnPalotes(n));

        teclado.close();
    }
}