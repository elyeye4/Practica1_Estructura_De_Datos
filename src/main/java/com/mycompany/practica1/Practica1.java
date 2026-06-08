/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practica1;

import javax.swing.JOptionPane;

/**
 *
 * @author Emilio
 */
public class Practica1 {

    public static void main(String[] args) {
        int numero = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el numero de elementos que desea tener en la lista"));
        
       int[] lista_numeros = new int[numero];
       
        for (int i = 0; i < numero; i++) {
            lista_numeros[i]=Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un numero a la lista: "));
        }
        
        Suma nuevaSuma = new Suma();
        int resultadoSumaRec = nuevaSuma.suma_recursiva(lista_numeros, 0);
        int resultadoSumaIte = nuevaSuma.suma_iterativa(lista_numeros,numero);
        
        Imprimir nuevaImpresion = new Imprimir();
        String resultadoRec = nuevaImpresion.imprimir_recursiva(lista_numeros, 0);
        
        
        
        JOptionPane.showInternalMessageDialog(null,"La lista ingresada es: \n" + 
                java.util.Arrays.toString(lista_numeros) + 
                "\n---------\n" +
                "El resultado de la suma de los elementos utilizando Recursividad es: \n" +
                resultadoSumaRec + 
                "\n---------\n" +
                "El resultado de la suma de los elementos utilizando Iteracion es: \n" +
                resultadoSumaIte+
                "\n---------\n" +
                "Los datos de la lista impresos utilizando Recursividad: \n" +
                resultadoRec
                 );
                
    }
}
