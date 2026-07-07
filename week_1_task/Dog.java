/**
 * Dog.java
 * Demonstrates INHERITANCE (extends Animal) and POLYMORPHISM
 * (overrides makeSound()).
 */
public class Dog extends Animal {

    private String breed; // extra field specific to Dog (encapsulated)

    public Dog(String name, int age, String breed) {
        super(name, age); // calls Animal's constructor
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String makeSound() {
        return "Woof! Woof!";
    }
}
