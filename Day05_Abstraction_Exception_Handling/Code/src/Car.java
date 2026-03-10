/**
 * Day 05 - Car extends Vehicle AND implements Driveable
 * Demonstrates: abstract class + interface combination
 */
public class Car extends Vehicle implements Driveable {

    private int fuelCapacity;

    public Car(String brand, int year, int fuelCapacity) {
        super(brand, year);
        this.fuelCapacity = fuelCapacity;
    }

    @Override
    public int getFuelCapacity() {
        return fuelCapacity;
    }

    @Override
    public void drive() {
        System.out.println(getBrand() + " is driving on the road.");
    }

    // Override default interface method
    @Override
    public void startEngine() {
        System.out.println(getBrand() + " engine roars to life!");
    }
}
