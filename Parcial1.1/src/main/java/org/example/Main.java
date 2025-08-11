package org.example;
import java.util.Scanner;

public class Main{

    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        int nivel;

        System.out.println("Generador de Numeros Escalera");
        System.out.println("-----------------------------");

        System.out.print("Ingrese el numero de niveles: ");
        nivel = teclado.nextInt();

        if(nivel < 1) {
            System.out.println("Error: el numero debe ser mayor o igual a 1");
        } else {
            // parte ascendente
            escaleraAscendente(nivel);

            // parte descendente
            escaleraDescendenteRecursiva(nivel-1);
        }
    }

    // procedimiento que imprime la escalera ascendente
    public static void escaleraAscendente(int n) {
        for(int i = 1; i <= n; i++) {
            imprimirLinea(i);
        }
    }

    // procedimiento que imprime la escalera descendente
    public static void escaleraDescendente(int n) {
        for(int i = n-1; i >= 1; i--) {
            imprimirLinea(i);
        }
    }


    public static void escaleraDescendenteRecursiva(int n) {
        if(n >= 1) {
            imprimirLinea(n);
            escaleraDescendenteRecursiva(n-1);
        }
    }

    // Metodo sobrecargado 1: imprimirLinea solo con nivel
    public static void imprimirLinea(int nivel) {
        for(int i = 1; i <= nivel; i++) {
            System.out.print(i);
        }
        System.out.println();
    }

    // Metodo sobrecargado 2: imprimirLinea con nivel y caracter
    public static void imprimirLinea(int nivel, char simbolo) {
        for(int i = 1; i <= nivel; i++) {
            System.out.print(simbolo);
        }
        System.out.println();
    }
}