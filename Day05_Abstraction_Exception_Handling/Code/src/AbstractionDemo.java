/**
 * Day 05 - Abstraction Demo (main class)
 */
public class AbstractionDemo {

    public static void main(String[] args) {

        Car car = new Car("Toyota", 2022, 50);

        // Using abstract class methods
        car.displayInfo();

        // Using interface methods
        car.startEngine();
        car.drive();

        // Static interface method called on interface type
        Driveable.showDrivingRule();
    }
}
