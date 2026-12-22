# Vehicle Management System

## A. Project Overview

The Vehicle Management System is a Java project designed to manage different types of vehicles and their drivers. The purpose of the project is to demonstrate principles—inheritance, composition and abstraction—in a clean architecture.

- Abstraction: The abstract base class `Vehicle` defines the shared blueprint `brand`, `year`, `driver` and declares abstract methods `startEngine()`, `stopEngine()`.
- Inheritance:Concrete subclasses `Car`, `Motorcycle`, `Truck` extend `Vehicle`, inheriting its fields and constructor logic while `super()` is adding attributes.
- Composition:`Vehicle` has-a `Driver`. Each vehicle object stores a reference to a `Driver` object, allowing drivers to be assigned flexibly and also assigning the same driver to multiple vehicles.

---

## B. Class Hierarchy

### Superclass and Subclasses
`Vehicle` (Abstract Superclass): Holds subclasses `brand`, `year`, `driver`, constructor, getter/setter for `driver`, a concrete `displayInfo()` method and abstract `startEngine()` and `stopEngine()` methods.

`Car`: Adds `doors` (`int`) and `fuelType` (`String`).

`Motorcycle`: Adds `hasSidecar` (`boolean`).

`Truck`:Adds `numAxles` (`int`) and `capacity` (`double`).

`Driver`:Stores `name` and `licenseNumber` with getters, setters  and `displayDriverInfo()`.

`Main`:Creates objects of vehicles and drivers, stores all vehicles in a `Vehicle[]` array and loops through them.
### Reflection
### Overridden Methods
Each subclass overrides the following methods from `Vehicle`:
`startEngine()` and `stopEngine()`:Provide vehicle-specific engine startup and shutdown messages.
`displayInfo()`:Calls `super.displayInfo()` to reuse the printing of `brand` and `year`, then appends subclass-specific details like `doors` or `fuelType`.

### Access Modifiers Used
`protected`:Used in `Vehicle` for `brand`, `year`, and the constructor `Vehicle(String brand, int year)` so subclasses can directly access shared fields and chain constructors.

`private`: Used in `Vehicle` : `driver`), `Car` : `doors`, `fuelType`, `Motorcycle`:  `hasSidecar`, `Truck`:  `numAxles`, `capacity` and `Driver`:  `name`, `licenseNumber`. Access is controlled through public getters and setters.

`public`: Used for classes, subclass constructors, overridden methods and utility methods like `displayDriverInfo()`, `getDriver()`and `setDriver()`.

---
## D.Screenshots
![Program Output](docs/screenshots/output.png)

## C. Instructions to Compile and Run

1. Open a terminal and navigate to the `src/` directory:
   ```bash
   cd src