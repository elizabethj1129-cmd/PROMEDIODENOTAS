/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.promediodenotas;

/**
 *
 * @author JANETH
 */
public class PROMEDIODENOTAS {
    
    public static double calcularPromedio(double nota1, double nota2) {
        double promedio = (nota1 + nota2) / 2;
        return promedio;
    }

    public static void main(String[] args) {
        
        double n1 = 9.5;
        double n2 = 10;
        
        double resultadoFinal = calcularPromedio(n1,n2);
        System.out.println("promedio de notas" + n1 + "y" + n2 + " es: " + resultadoFinal);
    }
}
