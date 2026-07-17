
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question3;

// Eagle can only FLY - cannot swim
// Eagle implements only Flyable interface
// This shows that not every flying creature can swim
// and not every swimming creature can fly
public class Eagle implements Flyable{
    
    private String name;
    private double altitude;

    public Eagle(String name) {
        this.name = name;
        this.altitude = 0.0;
    }

    @Override
    public void fly() {
        altitude = 500.0; // eagle flies very high
        System.out.println(name + " is soaring high in the sky!");
        System.out.println(name + " is flying at " + altitude + " meters.");
    }

    @Override
    public void land() {
        altitude = 0.0;
        System.out.println(name + " has landed on a mountain peak.");
    }

    @Override
    public double getAltitude() {
        return altitude;
    }

    public String getName() {
        return name;
    }

}
