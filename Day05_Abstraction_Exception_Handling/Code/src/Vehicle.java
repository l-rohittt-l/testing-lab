/**
 * Day 05 - Abstract class Vehicle
 */
public abstract class Vehicle {

    private String brand;
    private int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year  = year;
    }

    // Abstract method
    public abstract int getFuelCapacity();

    // Concrete method
    public void displayInfo() {
        System.out.println("Brand: " + brand + " | Year: " + year +
                           " | Fuel capacity: " + getFuelCapacity() + "L");
    }

    public String getBrand() { return brand; }
}
