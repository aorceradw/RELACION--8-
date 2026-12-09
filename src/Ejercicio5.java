// Angela Orcera Ruiz - 1º de DAW

public class Ejercicio5 {

    // Creo un array más grande y copio en él los valores de los dos arrays.
    public static int[] concatena(int[] a, int[] b) {
        int[] resultado = new int[a.length + b.length];

        // Copio primero los valores del primer array.
        for (int i = 0; i < a.length; i++) {
            resultado[i] = a[i];
        }

        // A continuación, copio el segundo array desde donde terminó el primero.
        for (int i = 0; i < b.length; i++) {
            resultado[a.length + i] = b[i];
        }

        return resultado;
    }

    // Muestro los números separados por comas.
    public static void mostrarArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);

            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Creo dos arrays, los junto y enseño el resultado.
    public static void main(String[] args) {
        int[] a = {8, 9, 0};
        int[] b = {1, 2, 3};

        mostrarArray(concatena(a, b));
    }
}
