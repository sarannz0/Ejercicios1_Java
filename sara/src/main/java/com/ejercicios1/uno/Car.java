package com.ejercicios1.uno;

// 1. Crea una clase Vehicle con un método move(). Luego crea una subclase Car que herede de Vehicle y agrega el método honk().

public class Car extends Vehicle {
    public void honk() {
        System.out.println("Car es una subclase que hereda de la clase Vehicle");
    }
}