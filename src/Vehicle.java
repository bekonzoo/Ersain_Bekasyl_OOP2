import java.util.Objects;

public abstract class Vehicle {
    protected final String brand;
    private final int year;
    private Driver driver;

    protected Vehicle(String brand, int year) {
        this.brand = Objects.requireNonNull(brand, "brand");
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }

    // Composition: create a driver record for this vehicle only.
    void createDriver(String name, String licenseNumber) {
        driver = new Driver(name, licenseNumber);
    }

    // Aggregation: several vehicles can use the same driver.
    void assignDriver(Driver driver) {
        this.driver = driver;
    }

    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("Driver: unassigned");
        } else {
            driver.displayDriverInfo();
        }
    }
}
