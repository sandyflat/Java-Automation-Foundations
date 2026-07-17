
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question5;

// Car class demonstrates BOTH relationships:
//
// COMPOSITION with Engine:
//   Car HAS-AN Engine
//   Engine is created INSIDE Car constructor
//   Engine cannot exist without Car
//   Engine's lifecycle is tied to Car's lifecycle
//
// AGGREGATION with Driver:
//   Car HAS-A Driver
//   Driver is created OUTSIDE and passed to Car
//   Driver can exist without Car
//   Driver can be assigned to multiple cars over time
public class Car {
    
    // Car's own fields
    private String brand;
    private String model;
    private int year;
    private String color;
    private double fuelLevel;     // 0.0 to 100.0 percent
    private boolean isCarRunning;

    // ── COMPOSITION ─────────────────────────────────────────────
    // Engine is a PART OF Car - inseparable
    // Engine does not have its own independent existence
    // Created INSIDE Car - lives and dies with Car
    // private field - only Car controls Engine
    private Engine engine;        // COMPOSITION

    // ── AGGREGATION ──────────────────────────────────────────────
    // Driver is associated WITH Car - but independent
    // Driver is passed FROM OUTSIDE - not created here
    // Car can have no driver (parked/empty)
    // Same driver can drive different cars
    // nullable - car can exist without driver
    private Driver driver;        // AGGREGATION - can be null

    // ── CONSTRUCTOR ──────────────────────────────────────────────
    // Constructor creates Engine INSIDE - COMPOSITION
    // Driver is NOT created here - passed in separately - AGGREGATION
    public Car(String brand,
               String model,
               int year,
               String color,
               String engineType,
               int horsepower,
               double displacement) {

        this.brand        = brand;
        this.model        = model;
        this.year         = year;
        this.color        = color;
        this.fuelLevel    = 100.0;
        this.isCarRunning = false;
        this.driver       = null; // no driver by default - car is empty

        // ── COMPOSITION happens HERE ─────────────────────────────
        // Engine is created INSIDE Car constructor
        // This is the KEY difference from aggregation
        // Nobody outside can create this Engine separately
        // Engine belongs exclusively to THIS car
        System.out.println("Creating Car : " + brand + " " + model);
        this.engine = new Engine(engineType, horsepower, displacement);
        System.out.println("Car created successfully!");
    }

    // ── AGGREGATION METHOD ───────────────────────────────────────
    // Driver is assigned to Car from OUTSIDE
    // This is the KEY difference from composition
    // Driver already exists before being assigned here
    // Driver can be assigned and removed at any time
    public void assignDriver(Driver driver) {
        this.driver = driver;
        System.out.println("Driver [" + driver.getName()
                + "] assigned to " + brand + " " + model);
    }

    // remove driver from car - driver still exists after this
    // this proves AGGREGATION - driver is independent
    public void removeDriver() {
        if (driver == null) {
            System.out.println("No driver assigned to this car.");
            return;
        }
        System.out.println("Removing driver ["
                + driver.getName() + "] from "
                + brand + " " + model);
        driver.exitCar(); // driver exits but still exists
        this.driver = null; // car reference to driver is gone
        // but Driver object still exists in memory - not destroyed
        // this is AGGREGATION - removal does not destroy driver
    }

    // ── CAR ACTIONS ──────────────────────────────────────────────

    // start the car - uses Composition (engine)
    public void startCar() {
        System.out.println("Starting " + brand + " " + model + "...");

        if (driver == null) {
            System.out.println("Warning: No driver in car. Starting anyway.");
        } else {
            System.out.println("Driver : " + driver.getName());
        }

        if (fuelLevel <= 0) {
            System.out.println("Cannot start - no fuel!");
            return;
        }

        // directly using engine - composition
        // Car controls Engine completely
        engine.start(); // COMPOSITION - Car uses its own Engine
        isCarRunning = true;
        System.out.println(brand + " " + model + " is now running!");
    }

    // accelerate - uses both
    public void accelerate(int rpm) {
        if (!isCarRunning) {
            System.out.println("Car is not running! Start it first.");
            return;
        }

        if (driver != null) {
            driver.drive(brand + " " + model); // AGGREGATION - uses Driver
        }

        engine.accelerate(rpm); // COMPOSITION - uses Engine
        fuelLevel -= 2.5; // fuel decreases
        System.out.println("Fuel level : " + fuelLevel + "%");
    }

    // stop the car
    public void stopCar() {
        System.out.println("Stopping " + brand + " " + model + "...");
        engine.stop(); // COMPOSITION - Car stops its Engine
        isCarRunning = false;

        if (driver != null) {
            driver.park(brand + " " + model); // AGGREGATION - Driver parks
        }

        System.out.println(brand + " " + model + " stopped.");
    }

    // simulate destroying/scrapping the car
    // Engine is destroyed WITH Car (COMPOSITION)
    // Driver is NOT destroyed - just unassigned (AGGREGATION)
    public void destroyCar() {
        System.out.println("Destroying car : " + brand + " " + model);

        // first remove driver - driver lives on
        if (driver != null) {
            removeDriver(); // driver exits and lives independently
            System.out.println("Driver survived car destruction - AGGREGATION");
        }

        // engine is destroyed with car - no choice
        System.out.println("Engine is destroyed along with Car - COMPOSITION");
        System.out.println("Engine [" + engine.getEngineType()
                + "] no longer exists.");
        // in real Java - engine object becomes eligible for
        // garbage collection when Car is garbage collected
        // because engine reference is only held by Car
        engine = null; // simulating engine destruction

        System.out.println(brand + " " + model + " has been destroyed!");
    }

    // print full car status
    public void printCarStatus() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           CAR STATUS                 ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println("Brand     : " + brand);
        System.out.println("Model     : " + model);
        System.out.println("Year      : " + year);
        System.out.println("Color     : " + color);
        System.out.println("Fuel      : " + fuelLevel + "%");
        System.out.println("Running   : " + isCarRunning);

        System.out.println("--- Engine (COMPOSITION) ---");
        if (engine != null) {
            engine.printEngineStatus();
        } else {
            System.out.println("  No engine - car destroyed");
        }

        System.out.println("--- Driver (AGGREGATION) ---");
        if (driver != null) {
            driver.printDriverInfo();
        } else {
            System.out.println("  No driver assigned currently");
        }

        System.out.println("╚══════════════════════════════════════╝");
    }

    // getters
    public String getBrand()      { return brand; }
    public String getModel()      { return model; }
    public Engine getEngine()     { return engine; }
    public Driver getDriver()     { return driver; }
    public boolean isCarRunning() { return isCarRunning; }
    public double getFuelLevel()  { return fuelLevel; }

}
