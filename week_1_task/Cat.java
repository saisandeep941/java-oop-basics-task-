/**
 * Cat.java
 * Another subclass of Animal - shows that different subclasses can
 * override the same method in their own way (POLYMORPHISM).
 */
public class Cat extends Animal {

    private boolean isIndoor;

    public Cat(String name, int age, boolean isIndoor) {
        super(name, age);
        this.isIndoor = isIndoor;
    }

    public boolean isIndoor() {
        return isIndoor;
    }

    public void setIndoor(boolean indoor) {
        isIndoor = indoor;
    }

    @Override
    public String makeSound() {
        return "Meow~";
    }
}
