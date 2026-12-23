# Vehicle Management System

**Assignment 2 · Inheritance and abstraction in Java**

## Project overview

This program shows how one loop can work with a car, a motorcycle and a truck. [Main.java](src/Main.java) assigns two drivers to the three vehicles and puts them in a `Vehicle[]` array. For each vehicle, it starts the engine, prints the vehicle and driver details, and stops the engine.

## Compile and run

Use a Java Development Kit (JDK). The project uses only the standard library and was tested with JDK 27. From the project folder, run these commands.

```sh
javac -d out src/*.java
java -cp out Main
```

## Class hierarchy

[Vehicle](src/Vehicle.java) is an abstract class. It defines what every vehicle can do. Its constructor stores the brand and year, and its concrete method `displayInfo()` prints them. Each subclass calls `super(brand, year)` to initialize these fields.

The methods `startEngine()` and `stopEngine()` are abstract. Each subclass overrides them with its own messages. Each also calls `super.displayInfo()` before printing its extra details.

| Direct subclass of Vehicle | Extra fields | Example output |
| --- | --- | --- |
| [Car](src/Car.java) | `doors`, `fuelType` | The Toyota has four doors and uses petrol. |
| [Motorcycle](src/Motorcycle.java) | `hasSidecar` | The Ural has a sidecar. |
| [Truck](src/Truck.java) | `capacity`, `numAxles` | The Volvo carries 12.5 tonnes and has three axles. |

Java chooses the method based on the actual object in the array. For example, the same call to `vehicle.startEngine()` prints a petrol engine message for the Toyota and a diesel engine message for the Volvo. This is polymorphism.

![UML class diagram of the three vehicle types and the two ways to assign a driver](docs/uml-diagram.png)

### Drivers, composition and aggregation

Each vehicle has one private `driver` field. [Driver](src/Driver.java) stores a name and license number and prints them using `displayDriverInfo()`.

- **Composition.** The car calls `createDriver("Dana Ali", "DEMO-101")`. It creates and keeps its own driver record.
- **Aggregation.** The motorcycle and truck receive the same `Driver` object through `assignDriver(arman)`. Changing one vehicle's driver leaves the other vehicle's assignment unchanged.
- **Null handling.** If a vehicle has no driver, it prints `Driver: unassigned`. Passing `null` to `assignDriver` clears the assignment. Constructors reject null text fields.

### Access modifiers

| Modifier | Example and purpose |
| --- | --- |
| `private` | Only `Vehicle` can directly change its `driver` field. |
| `protected` | Subclasses can use `brand` in their engine messages. |
| Default (no modifier) | Code in the same package can call `createDriver` and `assignDriver`. |
| `public` | The loop can call the engine and display methods on every vehicle. |

## Program output

The Toyota has its own driver. The repeated license number `DEMO-102` shows that the Ural and the Volvo share a driver. All driver details are fictional.

<img src="docs/screenshots/fleet.png" width="560" alt="Console output for the Toyota, Ural and Volvo with their drivers">

## Tests

On macOS or Linux, run the following command from the project folder.

```sh
sh tests/run.sh
```

The [test script](tests/run.sh) compares the output of the main loop and [individual tests](tests/VehicleTest.java) with the [expected output](tests/expected.txt). It checks the brand and year passed through the superclass constructor, the engine messages, vehicle details and driver assignments. It also checks what happens when a driver changes or is missing.

<img src="docs/screenshots/tests.png" width="560" alt="All vehicle tests passed">

## Reflection

Inheritance let me write the code for the brand and year once. The truck only needs to add its payload and axle count after calling `super.displayInfo()`. Overriding the engine methods kept the loop short because it never has to check which kind of vehicle it is processing.

The tricky part was choosing between protected and default access. Both work here because all the classes are in the same package. I used `protected` for the brand so a subclass in another package could still use it. I used default access for the driver assignment methods because only code in this package needs to call them.
