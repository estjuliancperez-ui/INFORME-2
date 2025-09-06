package practica_laboratorio_2;

import java.util.Scanner;

public class PRACTICA_LABORATORIO_2_MAIN {

    public static void mostrarMenuPrincipal() {
        System.out.println("=== Menú Principal ===");
        System.out.println("1. Punto 3.1 - Calculadora matricial");
        System.out.println("2. Punto 3.2 - Tabla comparativa de ordenamientos");
        System.out.println("3. Punto 3.3 - Programa con interfaz Gráfica");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Ejercicio_1 ejercicio_1 = new Ejercicio_1();
            Ejercicio_2 ejercicio_2 = new Ejercicio_2();
            boolean salir = false;
            
            while (!salir) {
                mostrarMenuPrincipal();
                String opcion = sc.nextLine();
                
                switch (opcion) {
                    case "1" : 
                        mostrarSubmenuPunto_1(ejercicio_1, sc);
                        break;
                    case "2" : 
                        mostrarSubmenuPunto_2(ejercicio_2, sc);
                        break;
                    case "3" : 
                        Gui objeto = new Gui();
                        objeto.setVisible(true);
                        break;
                    case "4" :
                        System.out.println("Saliendo del programa...");
                        salir = true;
                        break;
                          default : System.out.println("Opción inválida, intente de nuevo.");
                    break;
                }
            }
        }
    }

    public static void mostrarSubmenuPunto_1(Ejercicio_1 ejercicio_1, Scanner sc) {
        int opc = 0;
        int f1, c1, fa, ca, fb, cb, f, c;
        do {
            System.out.println("\nCalculadora Matricial");
            System.out.println("1. Suma de matrices");
            System.out.println("2. Producto de matrices");
            System.out.println("3. Inversa de una matriz");
            System.out.println("4. Producto de una matriz por un vector");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            if (sc.hasNextInt()) {
                opc = sc.nextInt();
                sc.nextLine(); // limpiar buffer
            } else {
                System.out.println("Entrada inválida, por favor ingrese un número.");
                sc.nextLine(); // limpiar entrada inválida
                continue;
            }

            switch (opc) {
                case 1 -> {
                    System.out.print("Filas: ");
                    f1 = sc.nextInt();
                    System.out.print("Columnas: ");
                    c1 = sc.nextInt();
                    double[][] A = ejercicio_1.leer(f1, c1);
                    double[][] B = ejercicio_1.leer(f1, c1);
                    double[][] S = ejercicio_1.sumar(A, B, f1, c1);
                    System.out.println("Resultado de la suma:");
                    ejercicio_1.imprimir(S, f1, c1);
                }
                case 2 -> {
                    System.out.print("Filas de A: ");
                    fa = sc.nextInt();
                    System.out.print("Columnas de A: ");
                    ca = sc.nextInt();
                    System.out.print("Filas de B: ");
                    fb = sc.nextInt();
                    System.out.print("Columnas de B: ");
                    cb = sc.nextInt(); 
                    
                    if (ca != fb) {
                        System.out.println("No se pueden multiplicar (columnas de A ≠ filas de B).");
                        break;
                    }
                    
                    double[][] M1 = ejercicio_1.leer(fa, ca);
                    double[][] M2 = ejercicio_1.leer(fb, cb);
                    double[][] P = ejercicio_1.multiplicar(M1, M2, fa, ca, cb);
                    System.out.println("Resultado del producto:");
                    ejercicio_1.imprimir(P, fa, cb);
                }
                case 3 -> {
                    System.out.print("Filas: ");
                    f= sc.nextInt();
                    System.out.print("Columnas: "); 
                    c= sc.nextInt();
                    double[][] M=ejercicio_1.leer(f,c);
                    double[][] Inv=ejercicio_1.inversa(M,f,c);
                    if(Inv.length>0){
                        System.out.println("Matriz inversa:");
                        ejercicio_1.imprimir(Inv,f,c);
                    }
                }
                
                case 4 -> {
                    System.out.print("Filas de la matriz: "); 
                    f = sc.nextInt();
                    System.out.print("Columnas de la matriz: ");
                    c = sc.nextInt();
                    
                    double[][] D = ejercicio_1.leer(f, c);
                    double[] v = new double[c];
                    System.out.println("Ingrese el vector de tamano " + c + ":");
                    for (int i = 0; i < c; i++)
                        v[i] = sc.nextDouble();
                    double[] r = ejercicio_1.multiplicarVector(D, v, f, c);
                    System.out.println("Resultado:");
                    for (int i = 0; i < f; i++) System.out.print(r[i] + "\t");
                    System.out.println();
                }
                case 5 -> {
                }
            }
        } while (opc != 5);
    }

    public static void mostrarSubmenuPunto_2(Ejercicio_2 ejercicio_2, Scanner sc) {
        while (true) {
            System.out.println("\n--- Submenú Punto 3.2 ---");
            System.out.println("1. Generar tabla comparativa");
            System.out.println("2. Regresar al menú principal");
            System.out.print("Seleccione una opción: ");

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1" : 
                    ejercicio_2.generarTablaComparativa();
                    break;
                case "2" : {
                    System.out.println("Regresando al menú principal...");
                    return;
                }
                default : 
                    System.out.println("Opción inválida, intente de nuevo.");
                    break;
            }
        }
    }
}