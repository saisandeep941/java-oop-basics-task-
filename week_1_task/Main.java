/**
 * Main.java
 * Entry point. Runs the basics demo, then demonstrates OOP concepts:
 * classes, objects, inheritance, polymorphism, and encapsulation.
 */
public class Main {
    public static void main(String[] args) {

        System.out.println("Java Basic Demo's: ");
        // ---- Part 1: Java basics ----
        BasicsDemo.main(args);

        // ---- Part 2: OOP concepts ----
        System.out.println("\n===== OOP Demo =====");

        // Creating objects (instances) of Dog and Cat
        Dog dog = new Dog("Rex", 3, "Labrador");
        Cat cat = new Cat("Whiskers", 2, true);

        // Encapsulation in action: fields are private, accessed via getters/setters
        dog.setAge(4); // valid update
        cat.setAge(-1); // invalid update -> setter rejects it, prints a warning

        // Polymorphism: an Animal reference can point to any subclass object,
        // and calling makeSound()/displayInfo() runs the SUBCLASS's version
        // at runtime, without Main needing to know which subclass it is.
        Animal[] animals = { dog, cat };
        for (Animal a : animals) {
            a.displayInfo();
        }

        System.out.println("\nDog breed: " + dog.getBreed());
        System.out.println("Is cat indoor? " + cat.isIndoor());
    }
}
