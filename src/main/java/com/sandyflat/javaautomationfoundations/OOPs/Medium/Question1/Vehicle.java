
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question1;

// abstract keyword makes this class abstract
// abstract class CANNOT be instantiated
// meaning you CANNOT do : Vehicle v = new Vehicle(); - this gives ERROR
// it is a blueprint - only child classes can be instantiated

public abstract class Vehicle {
    
    // fields - abstract class CAN have fields unlike interface
    private String brand;
    private int speed;
    
    // constructor - abstract class CAN have constructor
    // child class calls this using super()
    public Vehicle(String brand, int speed){
        this.brand = brand;
        this.speed = speed;
    }
    
    //getters
    public String getBrand(){
        return brand;
    }
    
    public int getSpeed(){
        return speed;
    }
    
    // ABSTRACT METHOD - no body, no curly braces
    // every child class MUST override this method
    // because every vehicle starts differently
    // Car starts with key, Bike starts with kick or button
    public abstract void start();
    
    // NORMAL (CONCRETE) METHOD - has body, has implementation
    // this is COMMON behavior shared by ALL vehicles
    // every vehicle stops the same way - by applying brakes
    // child classes do NOT need to override this
    // they get this method for FREE through inheritance
    public void stop(){
        System.out.println(brand + " is stopping by applying brakes...");
        System.out.println(brand + " has stopped safely.");
    }
    
    // another common method shared by all vehicles
    public void displayInfo() {
        System.out.println("Brand : " + brand);
        System.out.println("Speed : " + speed + " km/h");
    }

}
