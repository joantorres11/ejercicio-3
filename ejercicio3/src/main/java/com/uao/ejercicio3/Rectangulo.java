/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uao.ejercicio3;

/**
 *
 * @author USER
 */
public class Rectangulo {
    double base;
    double altura;

    public Rectangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }

    public double areaRectangulo(){
        return base * altura;
    }

    public double perimetroRectangulo(){
        return 2 * (base + altura);
    }
}

