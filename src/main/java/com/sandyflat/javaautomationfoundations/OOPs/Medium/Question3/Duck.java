
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question3;

// Duck implements BOTH Flyable AND Swimmable
// Duck has TWO capabilities - it can fly AND swim
// This is multiple interface implementation
// comma separated - implements Flyable, Swimmable
public class Duck implements Flyable, Swimmable{
    
    // Duck's own fields
    private String name;
    private String color;
    private double altitude;  // current flying altitude
    private double depth;     // current swimming depth

    // constructor
    public Duck(String name, String color) {
        this.name = name;
        this.color = color;
        this.altitude = 0.0;
        this.depth = 0.0;
    }
    
    // ── IMPLEMENTING Flyable INTERFACE METHODS ──────────────

    // Duck provides its OWN way of flying
    
    @Override
    public void fly() {
        altitude = 50.0; // duck flies at 50 meters
        System.out.println(name + " is flapping its wings and flying!");
        System.out.println(name + " is now flying at " + altitude + " meters.");
    }

    // Duck provides its OWN way of landing
    @Override
    public void land() {
        System.out.println(name + " is gliding down to land...");
        altitude = 0.0;
        System.out.println(name + " has landed safely on ground.");
    }

    // Duck provides its OWN altitude
    @Override
    public double getAltitude() {
        return altitude;
    }
    
    // ── IMPLEMENTING Swimmable INTERFACE METHODS ─────────────

    // Duck provides its OWN way of swimming
    @Override
    public void swim() {
        depth = 0.5; // duck swims near surface
        System.out.println(name + " is paddling its feet and swimming!");
        System.out.println(name + " is swimming at depth " + depth + " meters.");
    }

    // Duck provides its OWN way of diving
    @Override
    public void dive() {
        depth = 2.0; // duck can dive up to 2 meters
        System.out.println(name + " is diving underwater!");
        System.out.println(name + " is now at depth " + depth + " meters.");
    }

    // Duck provides its OWN depth
    @Override
    public double getDepth() {
        return depth;
    }

    // ── DUCK'S OWN METHOD ────────────────────────────────────

    // Duck has its own method not from any interface
    public void quack() {
        System.out.println(name + " says : Quack Quack!");
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

}
