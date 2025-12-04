package test;

import spring_Intro.Cat;
import spring_Intro.Dog;
import spring_Intro.Pet;

public class Test1 {
    public static void main(String[] args) {

        Pet baton = new Dog();
        Pet barsik = new Cat();
        baton.say();
        barsik.say();
    }
}
