package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question3;

// Swimmable interface - defines the contract for swimming ability
// Any class that implements Swimmable MUST provide swim() and getDepth()
// This represents a completely different capability from Flyable
public interface Swimmable {
    
    // every swimmable creature must be able to swim
    void swim();

    // every swimmable creature must be able to dive
    void dive();

    // every swimmable creature must report its depth
    double getDepth();

    // default method in Swimmable interface
    default void showSwimmingInfo() {
        System.out.println("This creature can swim at depth : "
                + getDepth() + " meters");
    }
}
