/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uao.ejercicio3;

/**
 *
 * @author USER
 */
public class Triangulo {
    double base;
    double altura;
    double lado1;
    double lado2;
    double lado3;

    public Triangulo(double base, double altura, double lado1, double lado2, double lado3) {
        this.base = base;
        this.altura = altura;
        this.lado1 = lado1;
        this.lado2 = lado2; 
        this.lado3 = lado3;
    }

    public double areaTriangulo(){
        return (base * altura) / 2;
    }

    public double perimetroTriangulo(double lado1, double lado2, double lado3){
        return lado1 + lado2 + lado3;
    }

    public Double calcularHitenusa(){
        return Math.sqrt(Math.pow(lado1, 2) + Math.pow(lado2, 2));
    }

    public String tipoDeTriangulo(){
        if(lado1 == lado2 && lado2 == lado3){
            return "Equilatero";
        } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            return "Isoceles";
        } else {
            return "Escaleno";
        }
    }
}
