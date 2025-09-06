package practica_laboratorio_2;

import java.util.Arrays;

public class Metodos_Ordenamiento {

    // Ordena el arreglo usando el método burbuja (ascendente)
    public static void burbuja(double[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    double temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Ordena el arreglo usando el método inserción (ascendente)
    public static void insercion(double[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            double key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // Ordena el arreglo usando el método selección (ascendente)
    public static void seleccion(double[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            double temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    // Ordena el arreglo usando mergesort (ascendente)
    public static void mergesort(double[] arr) {
        if (arr.length > 1) {
            int mid = arr.length / 2;
            double[] left = Arrays.copyOfRange(arr, 0, mid);
            double[] right = Arrays.copyOfRange(arr, mid, arr.length);

            mergesort(left);
            mergesort(right);

            merge(arr, left, right);
        }
    }

    // Método auxiliar para mergesort
    private static void merge(double[] arr, double[] left, double[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }
        while (i < left.length) {
            arr[k++] = left[i++];
        }
        while (j < right.length) {
            arr[k++] = right[j++];
        }
    }

    // Genera un arreglo de tamaño n con números aleatorios entre 0 y 10000
    public static double[] generarArreglo(int n) {
        double[] arr = new double[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Math.random() * 10000;
        }
        return arr;
    }

    // Copia un arreglo de double
    public static double[] copiarArreglo(double[] original) {
        return Arrays.copyOf(original, original.length);
    }
    
    // --- Métodos para Persona ---

    // Ordena arreglo de Persona por estatura (descendente) usando burbuja
    public static void burbujaEstatura(Persona[] arr) {
        int n = arr.length;
        for (int i = 0; i < n -1; i++) {
            for (int j = 0; j < n -1 - i; j++) {
                if (arr[j].getEstatura() < arr[j+1].getEstatura()) {
                    Persona temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    // Ordena arreglo de Persona por edad (descendente) usando burbuja
    public static void burbujaEdad(Persona[] arr) {
        int n = arr.length;
        for (int i = 0; i < n -1; i++) {
            for (int j = 0; j < n -1 - i; j++) {
                if (arr[j].getEdad() < arr[j+1].getEdad()) {
                    Persona temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    // Ordena arreglo de Persona por estatura (descendente) usando mergesort
    public static void mergesortEstatura(Persona[] arr) {
        if (arr.length > 1) {
            int mid = arr.length / 2;
            Persona[] left = Arrays.copyOfRange(arr, 0, mid);
            Persona[] right = Arrays.copyOfRange(arr, mid, arr.length);

            mergesortEstatura(left);
            mergesortEstatura(right);

            mergeEstatura(arr, left, right);
        }
    }

    private static void mergeEstatura(Persona[] arr, Persona[] left, Persona[] right) {
        int i=0, j=0, k=0;
        while (i < left.length && j < right.length) {
            if (left[i].getEstatura() >= right[j].getEstatura()) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }
        while (i < left.length) {
            arr[k++] = left[i++];
        }
        while (j < right.length) {
            arr[k++] = right[j++];
        }
    }

    // Ordena arreglo de Persona por edad (descendente) usando mergesort
    public static void mergesortEdad(Persona[] arr) {
        if (arr.length > 1) {
            int mid = arr.length / 2;
            Persona[] left = Arrays.copyOfRange(arr, 0, mid);
            Persona[] right = Arrays.copyOfRange(arr, mid, arr.length);

            mergesortEdad(left);
            mergesortEdad(right);

            mergeEdad(arr, left, right);
        }
    }

    private static void mergeEdad(Persona[] arr, Persona[] left, Persona[] right) {
        int i=0, j=0, k=0;
        while (i < left.length && j < right.length) {
            if (left[i].getEdad() >= right[j].getEdad()) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }
        while (i < left.length) {
            arr[k++] = left[i++];
        }
        while (j < right.length) {
            arr[k++] = right[j++];
        }
    }

    // Genera arreglo aleatorio de Personas
    public static Persona[] generarArregloPersonas(int n) {
        Persona[] arr = new Persona[n];
        for (int i = 0; i < n; i++) {
            String cedula = "ID" + (1000 + i);
            String nombre = "Persona" + (i + 1);
            double estatura = 1.5 + Math.random() * 0.5; // entre 1.5 y 2.0 metros
            int edad = 18 + (int)(Math.random() * 50); // entre 18 y 67 años
            arr[i] = new Persona(cedula, nombre, estatura, edad);
        }
        return arr;
    }

    // Copia arreglo de Persona
    public static Persona[] copiarArreglo(Persona[] original) {
        return Arrays.copyOf(original, original.length);
    }
}