package com.ejercicios1;

import com.ejercicios1.uno.Car;
import com.ejercicios1.dos.Student;
import com.ejercicios1.ocho.SavingsAccount;
import com.ejercicios1.seis.Bird;
import com.ejercicios1.seis.Eagle;
import com.ejercicios1.siete.Phone;
import com.ejercicios1.tres.Animal;
import com.ejercicios1.tres.Cat;
import com.ejercicios1.tres.Dog;
import com.ejercicios1.cuatro.*;
import com.ejercicios1.cinco.*;
import com.ejercicios1.nueve.*;


import java.util.ArrayList;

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
        main6(args);
        main7(args);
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
      Circle circulo = new Circle(6);
        Rectangle rectangulo = new Rectangle(4, 2);        

    }


        public static void main6(String[] args) {
            Eagle aguila = new Eagle();
            aguila.fly();

    }

        public static void main7(String[] args) {
            Phone celular = new Phone();


    }

    public static void main8(String[] args) {

        SavingsAccount cuenta = new SavingsAccount(1000, 0.05);

        cuenta.deposit(300);
        cuenta.withdraw(100);
        cuenta.addInterest();

        System.out.println("Saldo final: " + cuenta.getBalance());
    }


  
    public static void main9(String[] args) {
        
        Vehicle v2 = new Bike();
        Vehicle v3 = new Truck();

        v2.describe();
        v3.describe();
    }



        public static void main10(String[] args) {
            ArrayList<Animal> animales = new ArrayList<>();
            animales.add(new Dog());
            animales.add(new Cat());

            for (Animal a : animales) {
                a.makeSound();
            }



    }

}