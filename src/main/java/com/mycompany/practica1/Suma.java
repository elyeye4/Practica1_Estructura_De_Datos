/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practica1;

/**
 *
 * @author Emilio
 */
    
public class Suma {
    
    public int suma_recursiva(int[] lista, int indice) {
        if (indice == lista.length) {
            return 0;
        }
        return lista[indice] + suma_recursiva(lista, indice + 1);
    }

    public int suma_iterativa(int[] lista, int elementos) {
        int resultado=0;
        for (int i = 0; i <elementos ; i++) {
            resultado+=lista[i];
        }
        return resultado;
    
}
    
    
}