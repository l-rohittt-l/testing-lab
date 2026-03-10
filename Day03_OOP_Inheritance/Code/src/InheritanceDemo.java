/**
 * Day 03 - Inheritance Demo (main class)
 * Demonstrates: single, multilevel, hierarchical inheritance
 */
public class InheritanceDemo {

    public static void main(String[] args) {

        // Hierarchical: Dog and Cat both extend Animal
        Dog dog = new Dog("Buddy", 3, "Labrador");
        Cat cat = new Cat("Whiskers", 2, true);

        System.out.println("=== Hierarchical Inheritance ===");
        System.out.println(dog);
        System.out.println("Sound: " + dog.makeSound());
        System.out.println(cat);
        System.out.println("Sound: " + cat.makeSound());

        // Multilevel: GuideDog extends Dog extends Animal
        GuideDog guide = new GuideDog("Max", 5, "German Shepherd", "Alice");
        System.out.println("\n=== Multilevel Inheritance ===");
        System.out.println(guide);
        System.out.println(guide.guide());
        System.out.println("Sound: " + guide.makeSound());  // inherited from Dog

        // Polymorphic reference: Animal ref holding Dog object
        System.out.println("\n=== Polymorphic Array ===");
        Animal[] animals = { dog, cat, guide };
        for (Animal a : animals) {
            System.out.println(a.getName() + " says: " + a.makeSound());
        }

        // instanceof check
        System.out.println("\n=== instanceof ===");
        System.out.println("guide instanceof Dog    : " + (guide instanceof Dog));
        System.out.println("guide instanceof Animal : " + (guide instanceof Animal));
        System.out.println("cat instanceof Dog      : " + (cat instanceof Dog));
    }
}
