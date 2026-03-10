/**
 * Day 03 - Base class demonstrating encapsulation and inheritance
 */
public class Animal {

    // Instance variables (encapsulated)
    private String name;
    private int age;
    protected String type;

    // Constructor
    public Animal(String name, int age, String type) {
        this.name = name;
        this.age  = age;
        this.type = type;
    }

    // Getters and Setters (Encapsulation)
    public String getName() { return name; }
    public int    getAge()  { return age;  }
    public void   setAge(int age) {
        if (age > 0) this.age = age;
    }

    // Method to be overridden (Polymorphism)
    public String makeSound() {
        return "...";
    }

    // toString for readable output
    @Override
    public String toString() {
        return type + " [name=" + name + ", age=" + age + "]";
    }
}
