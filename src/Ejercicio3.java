import java.util.Scanner;

public class Ejercicio3 {

    public static void linea(char caracter, int repeticiones) {
        for (int i = 0; i < repeticiones; i++) {
            System.out.print(caracter);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Introduce la altura: ");
        int altura = entrada.nextInt();

        for (int i = altura; i > 0; i--) {
            linea('*', i);
        }

        entrada.close();
    }
}
