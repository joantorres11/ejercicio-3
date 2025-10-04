/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.ejercicio3;
import javax.swing.JOptionPane;
/**
 *
 * @author USER
 */
public class MainFiguras {
    public static void main(String[]  args){
        do {
            int opcion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese 1 para calcular circulo\n Ingrese 2 para calcular cuadrado\n Ingrese 3 para calcular rectangulo\n Ingrese 4 para calcular triangulon\n Ingrese 5 para salir "));
    
            switch (opcion) {
                case 1:
                    funcionCirculo();
                    break;
                case 2:
                    funcionCuadrado();
                    break;
                case 3:
                    funcionRectangulo();
                    break;
                case 4:
                    funcionTriangulo();
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, "Saliendo del programa");
                    System.exit(0);
                    break;

                default:
                    break;
            }

        } while (true);
    }

    public static void funcionCirculo(){
        double radio = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese el radio del circulo: "));
        Circulo circulo = new Circulo(radio);
        JOptionPane.showMessageDialog(null, String.format("El area del circulo es: %.2f\n El perimetro del circulo es: %.2f", circulo.areaCirculo(), circulo.perimetroCirculo()));
    }

    public static void funcionCuadrado(){
        double lado = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el lado del cuadrado: "));
        Cuadrado cuadrado = new Cuadrado(lado);
        JOptionPane.showMessageDialog(null, String.format("El area del caudrado es: %.2f\n El perimetro del cuadrado es: %.2f", cuadrado.areaCuadrado(), cuadrado.perimetroCuadrado()));
    }

    public static void funcionRectangulo(){
        double base = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la base del rectangulo : "));
        double altura = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la altura del rectangulo: "));
        Rectangulo rectangulo = new Rectangulo(base, altura);
        JOptionPane.showMessageDialog(null, String.format("El area del rectangulo es: %.2f\n El perimetro del rectangulo es: %.2f", rectangulo.areaRectangulo(), rectangulo.perimetroRectangulo()));
    }

    public static void funcionTriangulo(){
        double base = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la base del triangulo: "));
        double altura = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la altura del triangulo: "));
        double lado1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el lado 1 del triangulo: "));
        double lado2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el lado 2 del triangulo: "));
        double lado3 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el lado 3 del triangulo: "));
        Triangulo triangulo = new Triangulo(base, altura, lado1, lado2, lado3);
        JOptionPane.showMessageDialog(null, String.format("El area del triangulo es: %.2f\n El perimetro del triangulo es: %.2f\n La hipotenusa del triangulo es: %.2f\n El tipo de triangulo es: %s", triangulo.areaTriangulo(), triangulo.perimetroTriangulo(lado1, lado2, lado3), triangulo.calcularHitenusa(), triangulo.tipoDeTriangulo()));
    }
}
