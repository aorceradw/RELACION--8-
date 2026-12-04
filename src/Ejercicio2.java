import java.util.Scanner;

public class Ejercicio2 {
    public String convierteEnPalabras(int n) {
        String[] palabras = {
            "cero", "uno", "dos", "tres", "cuatro",
            "cinco", "seis", "siete", "ocho", "nueve"
        };

        String cifras = Integer.toString(n);
        String resultado = "";

        for (int i = 0; i < cifras.length(); i++) {
            int cifra = Integer.parseInt(cifras.substring(i, i + 1));
            resultado = resultado + palabras[cifra];

            if (i < cifras.length() - 1) {
                resultado = resultado + ", ";
            }
        }

        return resultado;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int n = entrada.nextInt();

        Ejercicio2 ejercicio = new Ejercicio2();
        System.out.println(ejercicio.convierteEnPalabras(n));

        entrada.close();
    }
}
