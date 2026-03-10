/**
 * Day 03 - GuideDog extends Dog (Multilevel Inheritance)
 * Animal → Dog → GuideDog
 */
public class GuideDog extends Dog {

    private String ownerName;

    public GuideDog(String name, int age, String breed, String ownerName) {
        super(name, age, breed);
        this.ownerName = ownerName;
    }

    public String guide() {
        return getName() + " is guiding " + ownerName;
    }

    @Override
    public String toString() {
        return super.toString() + ", owner=" + ownerName;
    }
}
