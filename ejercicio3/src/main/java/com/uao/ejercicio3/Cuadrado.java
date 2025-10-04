/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uao.ejercicio3;

/**
 *
 * @author USER
 */
public class Cuadrado {
    double lado;

    public Cuadrado(double lado){
        this.lado = lado;
    }

    public double  areaCuadrado(){
        return Math.pow(lado, 2);
    }

    public double perimetroCuadrado(){
        return 4 * lado;
    }
}