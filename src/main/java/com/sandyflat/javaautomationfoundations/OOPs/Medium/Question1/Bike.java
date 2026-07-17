
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question1;

// Bike extends Vehicle - Bike IS-A Vehicle
// Bike MUST implement start() because it is abstract in Vehicle
// Bike gets stop() and displayInfo() for FREE from Vehicle
public class Bike extends Vehicle{
    
    // Bike has its own extra field
    private boolean isElectric;
    
    //Constructor
    public Bike(String brand, int speed, boolean isElectric){
        super(brand, speed); // calls Vehicle constructor to set brand and speed
        this.isElectric = isElectric;
    }
    
    @Override
    public void start(){
        if(isElectric){
           System.out.println(getBrand() + " electric bike is starting...");
           System.out.println("Pressing electric start button...");
           System.out.println(getBrand() + " motor is running silently!");
        } else {
           System.out.println(getBrand() + " bike is starting...");
           System.out.println("Giving a kick start...");
           System.out.println(getBrand() + " engine is running! Putter Putter!"); 
        }
    }
    
    // Bike's own extra method - only Bike has this
    public void wheelie() {
        System.out.println(getBrand() + " is doing a wheelie!");
    }

}
