package com.ejercicios1.tres;

// 3. Crea una clase Animal con el método makeSound(). Haz que Dog diga “Woof” y Cat diga “Meow” sobrescribiendo ese método.

public class Dog extends Animal{
    
    @Override
    public void makeSound() {
        System.out.println("El perro dice: Woof");
    }
}
