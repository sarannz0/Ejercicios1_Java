package com.ejercicios1.cinco;

// 5. Crea una clase abstracta Shape con un método calculateArea(). Luego implementa ese método en Circle y Rectangle.

public class Circle extends Shape {
    private double radio;

    public Circle(double radius) {
        this.radio = radius;
    } 
}
