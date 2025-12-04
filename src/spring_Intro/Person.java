package spring_Intro;

public class Person {
    private Pet pet;

    public Person() {


    }


    public void setPet(Pet pet) {
        System.out.println("set pet");
        this.pet = pet;
    }

    public void callMyPet() {
        System.out.println("My pet is calling");
        pet.say();
    }
}
