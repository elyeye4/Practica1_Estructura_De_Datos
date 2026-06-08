/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practica1;

/**
 *
 * @author Emilio
 */
public class Imprimir {
    public String imprimir_recursiva(int[] lista, int indice) {
            if (indice == lista.length) {
                return ".";
            }
            return lista[indice] + ", " + imprimir_recursiva(lista, indice + 1);
        }

       


    }