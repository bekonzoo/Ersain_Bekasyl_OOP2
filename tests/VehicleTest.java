public class VehicleTest {
    public static void main(String[] args) {
        Car car = new Car("Ford", 2019, 2, "petrol");
        Motorcycle bike = new Motorcycle("Honda", 2024, false);
        Truck truck = new Truck("MAN", 2018, 8.5, 2);

        testVehicle(car);
        testVehicle(bike);
        testVehicle(truck);

        car.displayDriverInfo();
        Driver sam = new Driver("Sam", "TEST-1");
        car.assignDriver(sam);
        truck.assignDriver(sam);
        car.displayDriverInfo();
        truck.displayDriverInfo();

        // Changing the car's driver must leave the truck's driver unchanged.
        car.createDriver("Alex", "TEST-2");
        car.displayDriverInfo();
        truck.displayDriverInfo();

        truck.assignDriver(null);
        truck.displayDriverInfo();
    }

    static void testVehicle(Vehicle vehicle) {
        vehicle.startEngine();
        vehicle.displayInfo();
        vehicle.stopEngine();
    }
}
