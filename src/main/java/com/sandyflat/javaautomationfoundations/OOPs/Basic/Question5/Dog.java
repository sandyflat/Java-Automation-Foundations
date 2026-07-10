
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question5;

public class Dog extends Animal{
    
    private String breed;
    
    // constructor - notice we call super() to initialize parent fields
    public Dog(String name, String breed){
        super(name);
        this.breed = breed;
    }
    
    // Dog overrides sound() - Dog barks
    @Override
    public void sound(){
        System.out.println(getName() + "says! Woof Woof ...");
    }
    
    // Dog has its own extra method that Animal does not have
    public void fetch(){
        System.out.println(getName() + " is fetching the ball!");
    }

}
