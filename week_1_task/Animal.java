/**
 * Animal.java
 * Abstract base class - demonstrates ENCAPSULATION (private fields with
 * public getters/setters) and sets up the contract used for INHERITANCE
 * and POLYMORPHISM in Dog and Cat.
 */
public abstract class Animal {

    // private fields -> cannot be accessed directly from outside the class
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // ---- Getters ----
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // ---- Setters (with basic validation, a benefit of encapsulation) ----
    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be negative. Ignoring update.");
        }
    }

    // Abstract method: every subclass MUST provide its own version.
    // This is what enables runtime polymorphism.
    public abstract String makeSound();

    // Regular method inherited as-is by all subclasses
    public void displayInfo() {
        System.out.println(getName() + " (" + getAge() + " yrs) says: " + makeSound());
    }
}
