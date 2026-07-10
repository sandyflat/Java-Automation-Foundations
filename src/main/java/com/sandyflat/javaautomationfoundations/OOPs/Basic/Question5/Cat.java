
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question5;

public class Cat extends Animal{
    
    // Cat has its own extra field - isIndoor
    private boolean isIndoor;
    
    public Cat(String name, boolean isIndoor){
        super(name);    // calls Animal's constructor to set name
        this.isIndoor = isIndoor;
    }
    
    // Cat overrides sound() - Cat meows
    @Override
    public void sound(){
        System.out.println(getName() + " Says! Meow Meow....");
    }
    
    // Cat has its own extra method that Animal does not have
    public void purr() {
        System.out.println(getName() + " is purring...");
    }

}
