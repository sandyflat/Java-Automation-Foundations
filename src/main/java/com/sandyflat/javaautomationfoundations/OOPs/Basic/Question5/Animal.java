/*
Create a parent class Animal with method sound(). Create child classes 
Dog and Cat that override sound(). Call them using a parent class reference 
(practice polymorphism).
*/
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question5;

public class Animal {
    private String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public String getName(){
        return name;
    }
    
    // general sound method
    // child classes will override this with their own sound
    public void sound(){
        System.out.println(name + "makes the sound");
    }

}
