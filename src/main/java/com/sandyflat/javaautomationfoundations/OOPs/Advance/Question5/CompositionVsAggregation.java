/*
Design two classes Car and Engine to demonstrate the difference between 
Composition (Car has-an Engine, Engine cannot exist without Car) and Aggregation
(Car has-a Driver, Driver can exist independently of Car). Write both 
relationships with simple code.
*/
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question5;

public class CompositionVsAggregation {
    
    public static void main(String[] args) {
        
        // ──────────────────────────────────────────
        // PROOF 1 - COMPOSITION
        // Engine is created INSIDE Car
        // You cannot create Engine separately
        // Engine exists only because Car exists
        // ──────────────────────────────────────────
        System.out.println("████████████████████████████████████");
        System.out.println("███  PROOF 1 : COMPOSITION        ███");
        System.out.println("███  Car HAS-AN Engine             ███");
        System.out.println("████████████████████████████████████");
        System.out.println();

        System.out.println("Creating Car 1 - Engine created automatically inside:");
        System.out.println("---");

        // when Car is created - Engine is automatically created inside
        // you do NOT create Engine separately - it is composition
        Car car1 = new Car(
                "Toyota",
                "Camry",
                2023,
                "Silver",
                "Petrol",   // engine type
                150,        // horsepower
                2.5         // displacement
        );

        System.out.println();
        System.out.println("Notice: Engine was created AUTOMATICALLY inside Car");
        System.out.println("Nobody wrote: new Engine() separately outside");
        System.out.println("Engine and Car are created together - COMPOSITION");

        System.out.println();
        System.out.println("Car 1 status (no driver yet) :");
        car1.printCarStatus();

        System.out.println();

        // ──────────────────────────────────────────
        // PROOF 2 - AGGREGATION
        // Driver is created INDEPENDENTLY outside Car
        // Driver is then PASSED to Car
        // Driver exists before Car and after Car
        // ──────────────────────────────────────────
        System.out.println("████████████████████████████████████");
        System.out.println("███  PROOF 2 : AGGREGATION        ███");
        System.out.println("███  Car HAS-A Driver              ███");
        System.out.println("████████████████████████████████████");
        System.out.println();

        // Driver is created OUTSIDE - independently
        // Driver exists before any car is involved
        System.out.println("Creating Driver INDEPENDENTLY (before car) :");
        Driver driver1 = new Driver(
                "Sandip Sharma",
                28,
                "LIC-2024-KTM-001",
                "LMV",
                5
        );

        System.out.println();
        System.out.println("Driver exists independently. No car needed.");
        driver1.printDriverInfo();

        System.out.println();

        // now assign the independent driver to car
        // driver is PASSED to car - aggregation
        System.out.println("Assigning existing Driver to Car :");
        car1.assignDriver(driver1);

        System.out.println();
        System.out.println("Car status with driver assigned :");
        car1.printCarStatus();

        System.out.println();

        // ──────────────────────────────────────────
        // PROOF 3 - Key difference demonstrated
        // Remove driver from car - driver still lives
        // This is the PROOF of aggregation
        // ──────────────────────────────────────────
        System.out.println("████████████████████████████████████");
        System.out.println("███  PROOF 3 : KEY DIFFERENCE     ███");
        System.out.println("███  Remove driver - still exists  ███");
        System.out.println("████████████████████████████████████");
        System.out.println();

        System.out.println("Removing driver from car...");
        car1.removeDriver();

        System.out.println();

        // driver still exists and works independently after removal
        System.out.println("Driver still exists AFTER removal from car :");
        driver1.printDriverInfo(); // driver is alive and independent

        System.out.println();
        System.out.println("Driver can now drive a DIFFERENT car :");
        driver1.drive("Honda Civic"); // driver drives another car

        System.out.println();

        // ──────────────────────────────────────────
        // PROOF 4 - One driver, multiple cars
        // Driver can be assigned to different cars over time
        // This is the essence of aggregation - loose coupling
        // ──────────────────────────────────────────
        System.out.println("████████████████████████████████████");
        System.out.println("███  PROOF 4 : ONE DRIVER,        ███");
        System.out.println("███           MULTIPLE CARS        ███");
        System.out.println("████████████████████████████████████");
        System.out.println();

        // create two cars - each gets its OWN engine (composition)
        Car car2 = new Car("Honda", "Civic", 2022,
                "Blue", "Petrol", 130, 1.8);

        Car car3 = new Car("Tesla", "Model 3", 2024,
                "White", "Electric", 300, 0.0);

        System.out.println();

        // same driver1 can be assigned to different cars over time
        System.out.println("Assigning same driver to Car 2 :");
        car2.assignDriver(driver1);
        car2.startCar();
        car2.accelerate(1000);
        car2.stopCar();

        System.out.println();

        // remove from car2 and assign to car3
        System.out.println("Moving same driver to Car 3 :");
        car2.removeDriver();
        car3.assignDriver(driver1);
        car3.startCar();
        car3.accelerate(2000);
        car3.stopCar();

        System.out.println();

        // ──────────────────────────────────────────
        // PROOF 5 - Destroy Car
        // Engine is destroyed WITH Car (composition)
        // Driver survives car destruction (aggregation)
        // ──────────────────────────────────────────
        System.out.println("████████████████████████████████████");
        System.out.println("███  PROOF 5 : DESTROY CAR        ███");
        System.out.println("███  Engine dies, Driver survives  ███");
        System.out.println("████████████████████████████████████");
        System.out.println();

        System.out.println("State BEFORE destruction :");
        System.out.println("Car 2 engine : "
                + car2.getEngine().getEngineType()); // engine exists
        System.out.println("Driver alive : "
                + driver1.getName());               // driver alive

        System.out.println();
        System.out.println("Destroying Car 2...");
        car3.removeDriver(); // first remove driver from car3
        car2.destroyCar();   // destroy car2

        System.out.println();
        System.out.println("State AFTER destruction :");

        // engine is gone with car
        System.out.println("Car 2 engine : "
                + car2.getEngine()); // null - engine gone with car

        // driver still exists independently - aggregation proven
        System.out.println("Driver still alive : "
                + driver1.getName()); // alive!
        driver1.printDriverInfo();    // fully functional

        System.out.println();

        // ──────────────────────────────────────────
        // PROOF 6 - Multiple drivers for same car
        // Car can have different drivers at different times
        // This further proves aggregation
        // ──────────────────────────────────────────
        System.out.println("████████████████████████████████████");
        System.out.println("███  PROOF 6 : MULTIPLE DRIVERS   ███");
        System.out.println("███           ONE CAR              ███");
        System.out.println("████████████████████████████████████");
        System.out.println();

        // create two independent drivers
        Driver driver2 = new Driver(
                "Ram Thapa",
                35,
                "LIC-2020-PKR-002",
                "HMV",
                12
        );

        Driver driver3 = new Driver(
                "Sita Rai",
                30,
                "LIC-2022-BRT-003",
                "LMV",
                7
        );

        System.out.println();
        System.out.println("Both drivers exist independently.");
        System.out.println();

        // assign driver1 to car1
        System.out.println("Morning shift - Driver 1 drives Car 1 :");
        car1.assignDriver(driver1);
        car1.startCar();
        car1.accelerate(1500);
        car1.stopCar();

        System.out.println();

        // swap to driver2
        System.out.println("Afternoon shift - Driver 2 drives same Car 1 :");
        car1.removeDriver();
        car1.assignDriver(driver2);
        car1.startCar();
        car1.accelerate(1200);
        car1.stopCar();

        System.out.println();

        // swap to driver3
        System.out.println("Night shift - Driver 3 drives same Car 1 :");
        car1.removeDriver();
        car1.assignDriver(driver3);
        car1.startCar();
        car1.accelerate(900);
        car1.stopCar();

        System.out.println();

        // all 3 drivers still exist after car usage
        System.out.println("All 3 drivers still exist after car usage :");
        System.out.println("Driver 1 : " + driver1.getName() + " alive!");
        System.out.println("Driver 2 : " + driver2.getName() + " alive!");
        System.out.println("Driver 3 : " + driver3.getName() + " alive!");

        System.out.println();

        // ──────────────────────────────────────────
        // FINAL SUMMARY
        // ──────────────────────────────────────────
        System.out.println("████████████████████████████████████");
        System.out.println("███           SUMMARY             ███");
        System.out.println("████████████████████████████████████");
        System.out.println();
        System.out.println("COMPOSITION (Car - Engine):");
        System.out.println("  ✓ Engine created INSIDE Car constructor");
        System.out.println("  ✓ Engine cannot exist without Car");
        System.out.println("  ✓ Engine destroyed when Car is destroyed");
        System.out.println("  ✓ One Car has exactly ONE Engine");
        System.out.println("  ✓ STRONG / TIGHT relationship");
        System.out.println();
        System.out.println("AGGREGATION (Car - Driver):");
        System.out.println("  ✓ Driver created OUTSIDE Car independently");
        System.out.println("  ✓ Driver can exist without Car");
        System.out.println("  ✓ Driver survives when Car is destroyed");
        System.out.println("  ✓ One Driver can drive MULTIPLE Cars");
        System.out.println("  ✓ One Car can have MULTIPLE Drivers over time");
        System.out.println("  ✓ WEAK / LOOSE relationship");
    }

}
