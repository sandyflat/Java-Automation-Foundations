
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
