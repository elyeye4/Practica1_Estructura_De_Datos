/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practica1;

/**
 *
 * @author Juan Jose
 */
public class InversorNumeros {
    private int Numeros[];
    private int NumerosInverso[];
    private int NumerosLength;

    public InversorNumeros(int[] Numeros) {
        this.Numeros = Numeros;
        NumerosLength = Numeros.length;
        this.NumerosInverso = new int[NumerosLength];
    }
    public int[] InvertirIterativamente()
    {
        for(int i = 0; i<(NumerosLength); i++)
        {
            NumerosInverso[i] = Numeros[NumerosLength - 1 - i];
        }
        return NumerosInverso;
    }
    public int[] InvertirRecursivamente(int i, int[] ListaInversa)
    {
        if(i<NumerosLength)
        {
            ListaInversa[i] = Numeros[NumerosLength - 1 - i];
            return InvertirRecursivamente(i + 1, ListaInversa);
            
        }
        return ListaInversa;
    }
}
