
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question3;

public class ShapeTest {
    public static void main(String[] args){
        
        // Normal way - using child class reference
        Circle circle = new Circle(4.0);
        System.out.println("Area of circle is " + circle.area());
        
        Rectangle rectangle = new Rectangle(4.0,5.0);
        System.out.println("Area of rectangle is " + rectangle.area());
        
        System.out.println("------------");
        
        // IMPORTANT WAY - using Interface reference
        // Same concept as WebDriver driver = new ChromeDriver() in Selenium
        // Shape is interface, Circle and Rectangle are implementing classes
        
        Shape shape1 = new Circle(5.0);
        System.out.println("Area of circle is " + shape1.area());
        0
        Shape shape2 = new Rectangle(5.0,8.0);
        System.out.println("Area of rectangle is " + shape2.area());
        
        System.out.println("--------------");
    }

}
