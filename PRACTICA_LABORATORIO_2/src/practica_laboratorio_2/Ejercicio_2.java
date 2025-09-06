package practica_laboratorio_2;

public class Ejercicio_2 {

    public void generarTablaComparativa() {
    int[] tamaños = {100, 500, 1000, 5000, 10000};

    System.out.println("\nTabla comparativa de tiempos de ordenamiento (milisegundos):");
    System.out.printf("%-10s %-15s %-15s %-15s %-15s%n", "Tamaño", "Burbuja", "Inserción", "Selección", "Mergesort");

    for (int n : tamaños) {
        double[] original = Metodos_Ordenamiento.generarArreglo(n);

        double[] arrBurbuja = Metodos_Ordenamiento.copiarArreglo(original);
        long start = System.nanoTime();
        Metodos_Ordenamiento.burbuja(arrBurbuja);
        long end = System.nanoTime();
        double tiempoBurbuja = (end - start) / 1_000_000.0;

        double[] arrInsercion = Metodos_Ordenamiento.copiarArreglo(original);
        start = System.nanoTime();
        Metodos_Ordenamiento.insercion(arrInsercion);
        end = System.nanoTime();
        double tiempoInsercion = (end - start) / 1_000_000.0;

        double[] arrSeleccion = Metodos_Ordenamiento.copiarArreglo(original);
        start = System.nanoTime();
        Metodos_Ordenamiento.seleccion(arrSeleccion);
        end = System.nanoTime();
        double tiempoSeleccion = (end - start) / 1_000_000.0;

        double[] arrMerge = Metodos_Ordenamiento.copiarArreglo(original);
        start = System.nanoTime();
        Metodos_Ordenamiento.mergesort(arrMerge);
        end = System.nanoTime();
        double tiempoMerge = (end - start) / 1_000_000.0;

        System.out.printf("%-10d %-15.3f %-15.3f %-15.3f %-15.3f%n", n, tiempoBurbuja, tiempoInsercion, tiempoSeleccion, tiempoMerge);
    }
        System.out.println();
    }
}