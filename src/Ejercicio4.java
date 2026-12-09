// Angela Orcera Ruiz - 1º de DAW

public class Ejercicio4 {

    // Uno los números del array en un texto y lo devuelvo.
    public static String convierteArrayEnString(int[] a) {
        String resultado = "";

        for (int i = 0; i < a.length; i++) {
            resultado = resultado + a[i];
        }

        return resultado;
    }

    // Pruebo el método con arrays de distintos tamaños.
    public static void main(String[] args) {
        int[] vacio = {};
        int[] uno = {8};
        int[] varios = {6, 2, 5, 0, 1};

        System.out.println(convierteArrayEnString(vacio));
        System.out.println(convierteArrayEnString(uno));
        System.out.println(convierteArrayEnString(varios));
    }
}
