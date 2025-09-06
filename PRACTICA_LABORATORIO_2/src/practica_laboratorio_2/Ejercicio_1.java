package practica_laboratorio_2;

import java.util.Scanner;

public class Ejercicio_1 {
    
    public double[][] leer(int filas, int columnas) {
        Scanner sc = new Scanner(System.in);
        double[][] datos = new double[filas][columnas];
        System.out.println("Ingrese los valores de la matriz (" + filas + "x" + columnas + "):");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                datos[i][j] = sc.nextDouble();
            }
        }
        return datos;
    }
    
    public void imprimir(double[][] matriz, int f, int c) {
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
    
     public double[][] sumar(double[][] A, double[][] B, int f, int c) {
        double[][] R = new double[f][c];
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                R[i][j] = A[i][j] + B[i][j];
            }
        }
        return R;
    }
     
     public double[][] multiplicar(double[][] A, double[][] B, int fA, int cA, int cB) {
        double[][] R = new double[fA][cB];
        for (int i = 0; i < fA; i++) {
            for (int j = 0; j < cB; j++) {
                for (int k = 0; k < cA; k++) {
                    R[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return R;
    }
     
     public double[] multiplicarVector(double[][] A, double[] v, int f, int c) {
        double[] r = new double[f];
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                r[i] += A[i][j] * v[j];
            }
        }
        return r;
    }
     
     public double[][] inversa(double[][] A, int f, int c){
        if(f!=c){
            System.out.println("La matriz no es cuadrada, no tiene inversa");
             return new double[0][0];
        }
        int n=f;
        double[][] m = new double[n][2*n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                m[i][j]=A[i][j];
            }
            m[i][i+n]=1;
        }
        for(int i=0;i<n;i++){
            if(m[i][i]==0){
                int k=i+1;
                while(k<n && m[k][i]==0){
                    k++;
                }
                if(k==n){
                    System.out.println("No tiene inversa (det=0)");
                    return new double[0][0];
                }
                double[] tmp=m[i];
                m[i]=m[k];
                m[k]=tmp;
            }
            double pivote=m[i][i];
            for(int j=0;j<2*n;j++){
                m[i][j]=m[i][j]/pivote;
            }
            for(int k=0;k<n;k++){
                if(k!=i){
                    double factor=m[k][i];
                    for(int j=0;j<2*n;j++){
                        m[k][j]=m[k][j]-factor*m[i][j];
                    }
                }
            }
        }
        double[][] inv = new double[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                inv[i][j]=m[i][j+n];
            }
        }
        return inv;
    }
}
