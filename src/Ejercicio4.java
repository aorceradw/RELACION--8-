public class Ejercicio4 {

    public static String convierteArrayEnString(int[] a) {
        String resultado = "";

        for (int i = 0; i < a.length; i++) {
            resultado = resultado + a[i];
        }

        return resultado;
    }

    public static void main(String[] args) {
        int[] vacio = {};
        int[] uno = {8};
        int[] varios = {6, 2, 5, 0, 1};

        System.out.println(convierteArrayEnString(vacio));
        System.out.println(convierteArrayEnString(uno));
        System.out.println(convierteArrayEnString(varios));
    }
}
