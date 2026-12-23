public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "petrol");
        Motorcycle motorcycle = new Motorcycle("Ural", 2020, true);
        Truck truck = new Truck("Volvo", 2021, 12.5, 3);

        car.createDriver("Dana Ali", "DEMO-101");

        Driver arman = new Driver("Arman Bek", "DEMO-102");
        motorcycle.assignDriver(arman);
        truck.assignDriver(arman);

        // Each vehicle runs its own version of the engine methods.
        Vehicle[] vehicles = {car, motorcycle, truck};
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
            System.out.println();
        }
    }
}
