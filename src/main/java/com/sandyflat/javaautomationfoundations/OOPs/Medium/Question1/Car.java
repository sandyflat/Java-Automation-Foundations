
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question1;

// Car extends Vehicle - Car IS-A Vehicle
// Car MUST implement start() because it is abstract in Vehicle
// Car gets stop() and displayInfo() for FREE from Vehicle
public class Car extends Vehicle{
    
    // Car has its own extra field
    private int numberOfDoors;
    
    //Constructor
    public Car(String brand, int speed, int numberOfDoors){
        super(brand, speed); // calls Vehicle constructor to set brand and speed
        this.numberOfDoors = numberOfDoors;
    }
    
    // Car MUST implement start() - it is compulsory
    // if Car does not implement start() - Java gives COMPILATION ERROR
    // Car starts with a key or push button
    
    @Override
    public void start(){
        System.out.println(getBrand() + " car is starting...");
        System.out.println("Inserting key and turning ignition...");
        System.out.println(getBrand() + " engine is running! Vroom Vroom!");
    }
    
    // Car's own extra method - only Car has this
    public void openTrunk() {
        System.out.println(getBrand() + " trunk is now open.");
    }

}
