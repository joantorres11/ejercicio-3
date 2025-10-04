/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uao.ejercicio3;

/**
 *
 * @author USER
 */
public class Circulo {
    double radio;

    public Circulo(double radio){
        this.radio = radio;
    }

    public double areaCirculo(){
        return Math.PI * Math.pow(radio, 2);
    }

    public double perimetroCirculo(){
        return 2 * Math.PI * radio;
    }
}

