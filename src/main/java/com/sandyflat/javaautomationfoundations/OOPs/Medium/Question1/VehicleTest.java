/*
Create an abstract class Vehicle with an abstract method start() and a normal 
method stop(). Create two subclasses Car and Bike implementing start().
*/
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question1;

public class VehicleTest {
    public static void main(String[] args) {
        
        // ──────────────────────────────────────────
        // THIS WILL GIVE COMPILATION ERROR
        // You CANNOT create object of abstract class
        // ──────────────────────────────────────────
        // Vehicle v = new Vehicle("Generic", 100); // ERROR!

        // ──────────────────────────────────────────
        // WAY 1 - Normal way using child class reference
        // ──────────────────────────────────────────
        System.out.println("=== Way 1 - Child class reference ===");
        
        Car car = new Car("Toyota", 180, 4);
        car.displayInfo();    // inherited from Vehicle - FREE method
        car.start();          // Car's own implementation
        car.stop();           // inherited from Vehicle - FREE method
        car.openTrunk();      // Car specific method
        
        System.out.println("---------");
        
        Bike bike = new Bike("Royal Enfield", 130, false);
        bike.displayInfo();   // inherited from Vehicle - FREE method
        bike.start();         // Bike's own implementation
        bike.stop();          // inherited from Vehicle - FREE method
        bike.wheelie();       // Bike specific method

        System.out.println("---");
        
        // ──────────────────────────────────────────
        // WAY 2 - Abstract class reference (Polymorphism)
        // Same concept as Animal animal = new Dog() from OOPs basic Q5
        // ──────────────────────────────────────────
        System.out.println("=== Way 2 - Abstract class reference (Polymorphism) ===");

        Vehicle vehicle1 = new Car("Honda", 160, 2);
        vehicle1.start();       // calls Car's start()
        vehicle1.stop();        // calls Vehicle's stop() - same for everyone
        vehicle1.displayInfo(); // calls Vehicle's displayInfo()
        
        System.out.println("---");

        Vehicle vehicle2 = new Bike("Yamaha", 140, true);
        vehicle2.start();       // calls Bike's start()
        vehicle2.stop();        // calls Vehicle's stop() - same for everyone
        vehicle2.displayInfo(); // calls Vehicle's displayInfo()

        System.out.println("---");
        
        // ──────────────────────────────────────────
        // WAY 3 - Array of abstract class type
        // Same as Animal[] from Q5
        // ──────────────────────────────────────────
        System.out.println("=== Way 3 - Array of abstract class type ===");
        
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = new Car("BMW", 250, 4);
        vehicles[1] = new Bike("KTM", 200, false);
        vehicles[2] = new Car("Tesla", 220, 4);

        for (Vehicle vehicle : vehicles) {
            System.out.println("--- Starting " + vehicle.getBrand() + " ---");
            vehicle.start(); // each vehicle starts in its own way
            vehicle.stop();  // all vehicles stop the same way
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // THIS IS HOW IT CONNECTS TO SELENIUM FRAMEWORK
        // BaseTest is like Vehicle
        // LoginTest, SignupTest are like Car, Bike
        // ──────────────────────────────────────────
        System.out.println("=== How this connects to Selenium Framework ===");
        System.out.println("Vehicle    = BaseTest (abstract class)");
        System.out.println("start()    = runTest() (abstract - each test implements own)");
        System.out.println("stop()     = teardown() (concrete - shared by all tests)");
        System.out.println("Car        = LoginTest (implements runTest())");
        System.out.println("Bike       = SignupTest (implements runTest())");
    }

}
