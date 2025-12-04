package test;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import spring_Intro.Dog;
import spring_Intro.Person;

public class Test3 {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("ApplicationContext.xml");

        Person person = context.getBean(Person.class);
        person.callMyPet();
        context.close();

    }
}
