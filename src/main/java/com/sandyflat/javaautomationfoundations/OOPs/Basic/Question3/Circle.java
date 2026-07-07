
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question3;

// Circle class is IMPLEMENTING the Shape interface
// implements keyword means - Circle is agreeing to follow Shape's rules
// Circle is saying - "I promise I will provide area() method"

public class Circle implements Shape{
    
    // Circle has its own field - radius
    private double radius;
    
    // constructor
    public Circle(double radius){
        this.radius = radius;
    }
    
    // Circle is providing its OWN way of calculating area
    // Formula for circle area = PI x radius x radius
    
    @Override
    public double area(){
        return Math.PI * radius * radius;
    }
   
}
