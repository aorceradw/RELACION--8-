// Angela Orcera Ruiz - 1º de DAW
// En este ejercicio reúno funciones para trabajar con arrays de enteros.

import java.util.Random;

public class Ejercicio6 {

    // Creo un array y relleno cada posición con un número aleatorio entre los límites.
     static int[] generaArrayInt(int n, int minimo, int maximo) {
        int[] array = new int[n];
        Random aleatorio = new Random();

        for (int i = 0; i < array.length; i++) {
            array[i] = aleatorio.nextInt(maximo - minimo + 1) + minimo;
        }

        return array;
    }

    // Empiezo con el primer número y voy guardando el menor que encuentro.
     static int minimoArrayInt(int[] array) {
        int minimo = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] < minimo) {
                minimo = array[i];
            }
        }

        return minimo;
    }

    // Igual que para el mínimo, pero buscando el número más grande.
     static int maximoArrayInt(int[] array) {
        int maximo = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maximo) {
                maximo = array[i];
            }
        }

        return maximo;
    }

    // Sumo todos los valores y divido entre la cantidad de números del array.
     static double mediaArrayInt(int[] array) {
        int suma = 0;

        for (int i = 0; i < array.length; i++) {
            suma = suma + array[i];
        }

        return (double) suma / array.length;
    }

    // Recorro el array y devuelvo true en cuanto encuentro el número.
     static boolean estaEnArrayInt(int[] array, int numero) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == numero) {
                return true;
            }
        }
        return false;
    }

    // Devuelvo el índice de la primera coincidencia; si no está, devuelvo -1.
     static int posicionEnArray(int[] array, int numero) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == numero) {
                return i;
            }
        }
        return -1;
    }

    // Copio los valores en otro array empezando por el último.
     static int[] volteaArrayInt(int[] array) {
        int[] resultado = new int[array.length];

        for (int i = 0; i < array.length; i++) {
            resultado[i] = array[array.length - 1 - i];
        }

        return resultado;
    }

    // Coloco cada valor unas posiciones más adelante y vuelvo al inicio si hace falta.
     static int[] rotaDerechaArrayInt(int[] array, int posiciones) {
        int[] resultado = new int[array.length];

        if (array.length == 0) {
            return resultado;
        }

        posiciones = posiciones % array.length;

        for (int i = 0; i < array.length; i++) {
            int nuevaPosicion = i + posiciones;
            if (nuevaPosicion >= array.length) {
                nuevaPosicion = nuevaPosicion - array.length;
            }
            resultado[nuevaPosicion] = array[i];
        }

        return resultado;
    }

    // Hago lo mismo que al rotar a la derecha, pero moviendo los valores hacia la izquierda.
     static int[] rotaIzquierdaArrayInt(int[] array, int posiciones) {
        int[] resultado = new int[array.length];

        if (array.length == 0) {
            return resultado;
        }

        posiciones = posiciones % array.length;

        for (int i = 0; i < array.length; i++) {
            int nuevaPosicion = i - posiciones;
            if (nuevaPosicion < 0) {
                nuevaPosicion = nuevaPosicion + array.length;
            }
            resultado[nuevaPosicion] = array[i];
        }

        return resultado;
    }

    // Muestro los valores entre corchetes y separados por comas.
     static void mostrarArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}   
