/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practicaenclase;



import java.util.Scanner;

/**
 * Practica en clase: descuentos, calculadora, triangulo y centinela.
 * @author Sonia Garcia Hernandez
 */
public class PracticaEnClase {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Descuentos escalonados
        System.out.print("Monto: ");
        double monto = sc.nextDouble();
        double tasa;
        if (monto < 100) {
            tasa = 0.0;
        } else if (monto < 300) {
            tasa = 0.05;
        } else if (monto < 500) {
            tasa = 0.10;
        } else {
            tasa = 0.15;
        }
        double descuento = monto * tasa;
        System.out.printf("Descuento: $%.2f | Total: $%.2f%n", descuento, monto - descuento);

        // 2. Calculadora con switch
        System.out.print("Num1, Num2 y operador (+, -, *, /): ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        char op = sc.next().charAt(0);
        switch (op) {
            case '+':
                System.out.println("Resultado: " + (a + b));
                break;
            case '-':
                System.out.println("Resultado: " + (a - b));
                break;
            case '*':
                System.out.println("Resultado: " + (a * b));
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Error: division por cero");
                } else {
                    System.out.println("Resultado: " + (a / b));
                }
                break;
            default:
                System.out.println("Operador invalido");
                break;
        }

        // 3. Triangulo
        System.out.print("Lados l1, l2, l3: ");
        double l1 = sc.nextDouble();
        double l2 = sc.nextDouble();
        double l3 = sc.nextDouble();
        if (l1 > 0 && l2 > 0 && l3 > 0 && l1 + l2 > l3 && l1 + l3 > l2 && l2 + l3 > l1) {
            if (l1 == l2 && l2 == l3) {
                System.out.println("Equilatero");
            } else if (l1 == l2 || l1 == l3 || l2 == l3) {
                System.out.println("Isosceles");
            } else {
                System.out.println("Escaleno");
            }
        } else {
            System.out.println("No forman un triangulo");
        }

        // 4. Centinela -1
        int cantidad = 0;
        double suma = 0;
        Double mayor = null;
        System.out.println("Ingresa numeros (-1 para terminar):");
        while (true) {
            double n = sc.nextDouble();
            if (n == -1) {
                break;
            }
            cantidad++;
            suma += n;
            if (mayor == null || n > mayor) {
                mayor = n;
            }
        }
        if (cantidad == 0) {
            System.out.println("No se ingresaron numeros validos (primer valor fue -1).");
        } else {
            System.out.printf("Cantidad: %d | Promedio: %.2f | Mayor: %.2f%n",
                    cantidad, suma / cantidad, mayor);
        }

        sc.close();
    }
}
