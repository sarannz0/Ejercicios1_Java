package com.ejercicios1.dos;

// 2. Define una clase Person con los atributos name y age. Luego crea una clase Student que agregue el atributo grade y un método study().

public class Student extends Person{
    private int grade;

    public void study() {
        System.out.println("Un estudiante estudiando..." + grade);
    }

}
