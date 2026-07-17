package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question3;

// Flyable interface - defines the contract for flying ability
// Any class that implements Flyable MUST provide fly() and getAltitude()
// This represents one capability / one behavior
public interface Flyable {
    
    // every flyable creature must be able to fly
    void fly();

    // every flyable creature must be able to land
    void land();

    // every flyable creature must report its altitude
    double getAltitude();

    // default method - Java 8 feature
    // interface CAN have a method with body using default keyword
    // implementing class gets this for free - does not need to override
    // but CAN override if needed
    default void showFlyingInfo() {
        System.out.println("This creature can fly at altitude : "
                + getAltitude() + " meters");
    }
}
