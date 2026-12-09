
public class PruebaEjercicio6 {
    public static void main(String[] args) {
        int[] array = Ejercicio6.generaArrayInt(6, 1, 10);

        Ejercicio6.mostrarArray(array);
        System.out.println("Mínimo: " + Ejercicio6.minimoArrayInt(array));
        System.out.println("Máximo: " + Ejercicio6.maximoArrayInt(array));
        System.out.println("Media: " + Ejercicio6.mediaArrayInt(array));
        System.out.println("¿Está el 5?: " + Ejercicio6.estaEnArrayInt(array, 5));
        System.out.println("Posición del 5: " + Ejercicio6.posicionEnArray(array, 5));

        System.out.print("Volteado: ");
        Ejercicio6.mostrarArray(Ejercicio6.volteaArrayInt(array));

        System.out.print("Rotado a la derecha 2 posiciones: ");
        Ejercicio6.mostrarArray(Ejercicio6.rotaDerechaArrayInt(array, 2));

        System.out.print("Rotado a la izquierda 2 posiciones: ");
        Ejercicio6.mostrarArray(Ejercicio6.rotaIzquierdaArrayInt(array, 2));
    }
}
