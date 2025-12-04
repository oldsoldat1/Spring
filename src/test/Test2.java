package test;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import spring_Intro.Pet;

public class Test2 {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("ApplicationContext.xml");
        Pet pet = context.getBean("myPet",  Pet.class);
        pet.say();
        context.close();
    }
}
