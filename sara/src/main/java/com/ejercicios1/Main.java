package com.ejercicios1;

import com.ejercicios1.uno.Car;
import com.ejercicios1.dos.Student;
import com.ejercicios1.tres.Cat;
import com.ejercicios1.tres.Dog;
import com.ejercicios1.cuatro.*;

// 6. Crea una clase Bird con el método fly(). Luego crea Eagle que sobrescriba fly() pero también llame al método original con super.fly().

// 7. Haz una clase Device con un constructor que imprima “Device created”. Luego crea Phone que herede de Device y en su constructor imprima “Phone ready”.

// 8. Account tiene un saldo y métodos para deposit() y withdraw(). SavingsAccount hereda y agrega un método addInterest().

// 9. Crea una clase Vehicle y tres subclases: Car, Bike y Truck, cada una con un método describe() sobrescrito.

// 10. Crea un ArrayList<Animal> que contenga instancias de Dog, Cat y Bird. Recorre la lista y llama a makeSound().

public class Main {
    public static void main(String[] args) {
        System.out.println("**** Ejercicios POO - Herencia ****\n");

        Car carro = new Car();
        carro.move();
        carro.honk();

        main2(args);
        main3(args);
        main4(args);
        main5(args);
    }

    public static void main2(String[] args) {
        System.out.println("**** Ejercicios POO - Herencia ****\n");

        Student estudiante = new Student();
        estudiante.study();
    }

    public static void main3(String[] args) {
        Dog perro = new Dog();
        Cat gato = new Cat();

        perro.makeSound();
        gato.makeSound();

    }

    public static void main4(String[] args) {
        Manager manager = new Manager();
        System.out.println("Manager se esta ejecutando...");
    }

    public static void main5(String[] args) {
        

    }

}