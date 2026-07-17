
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question3;

// Fish can only SWIM - cannot fly
// Fish implements only Swimmable interface
public class Fish implements Swimmable{

    private String name;
    private double depth;

    public Fish(String name) {
        this.name = name;
        this.depth = 0.0;
    }

    @Override
    public void swim() {
        depth = 10.0;
        System.out.println(name + " is swimming gracefully!");
        System.out.println(name + " is swimming at depth " + depth + " meters.");
    }

    @Override
    public void dive() {
        depth = 50.0;
        System.out.println(name + " is diving deep into the ocean!");
        System.out.println(name + " reached depth of " + depth + " meters.");
    }

    @Override
    public double getDepth() {
        return depth;
    }

    public String getName() {
        return name;
    }
}
