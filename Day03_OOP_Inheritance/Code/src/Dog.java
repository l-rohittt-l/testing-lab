/**
 * Day 03 - Dog extends Animal (Single Inheritance)
 */
public class Dog extends Animal {

    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age, "Dog");  // call parent constructor
        this.breed = breed;
    }

    // Method Overriding
    @Override
    public String makeSound() {
        return "Woof!";
    }

    public String getBreed() { return breed; }

    @Override
    public String toString() {
        return super.toString() + ", breed=" + breed;
    }
}
