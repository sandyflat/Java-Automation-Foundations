/*
Create a parent class Animal with method sound(). Create child classes 
Dog and Cat that override sound(). Call them using a parent class reference 
(practice polymorphism).
*/
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question5;

public class PolymorphismTest {
    
    public static void main(String[] args){
        // ──────────────────────────────────────────
        // WAY 1 - Normal way using child class reference
        // ──────────────────────────────────────────
        Dog dog = new Dog("Tommy", "Labrador");
        dog.sound();      // calls Dog's sound()
        dog.fetch();      // Dog specific method - works fine
        
        Cat cat = new Cat("Kitty", true);
        cat.sound();   // calls Cat's sound()
        cat.purr();    // Cat specific method - works fine
        
        System.out.println("---");

        // ──────────────────────────────────────────
        // WAY 2 - Polymorphism way - Parent reference, Child object
        // THIS IS THE MOST IMPORTANT PART
        // ──────────────────────────────────────────
        
        System.out.println("=== Way 2 - Parent class reference (Polymorphism) ===");

        // Animal reference holding Dog object
        // Java decides at RUNTIME which sound() to call
        // It calls Dog's sound() because actual object is Dog
        Animal animal1 = new Dog("Bruno", "German Shepherd");
        animal1.sound(); // prints "Bruno says : Woof! Woof!"

        // Animal reference holding Cat object
        // Java decides at RUNTIME which sound() to call
        // It calls Cat's sound() because actual object is Cat
        Animal animal2 = new Cat("Whiskers", false);
        animal2.sound(); // prints "Whiskers says : Meow! Meow!"

        System.out.println("--------");
        
        // ──────────────────────────────────────────
        // IMPORTANT NOTE - parent reference cannot call child specific methods
        // ──────────────────────────────────────────

        // animal1.fetch(); // COMPILATION ERROR - Animal does not know fetch()
        // animal2.purr();  // COMPILATION ERROR - Animal does not know purr()

        // To call child specific method you need to CAST it
        // This is called DOWNCASTING
        
        Dog castedDog = (Dog) animal1;
        castedDog.fetch(); // now works because reference is Dog type

        System.out.println("---");
        
        // ──────────────────────────────────────────
        // WAY 3 - Array of parent type - MOST POWERFUL USE
        // This is how Selenium handles list of WebElements
        // ──────────────────────────────────────────
        
        System.out.println("=== Way 3 - Array of parent type ===");
        
        Animal[] animals = new Animal[4];
        animals[0] = new Dog("Tommy", "Labrador");
        animals[1] = new Cat("Kitty", true);
        animals[2] = new Dog("Bruno", "German Shepherd");
        animals[3] = new Cat("Whiskers", false);
        
        // same loop, same method call
        // but each animal makes its OWN sound
        // Java decides at runtime which sound() to call
        for (Animal animal : animals) {
            animal.sound();
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // WAY 4 - Method accepting parent type parameter
        // This is very common pattern in automation frameworks
        // ──────────────────────────────────────────
        System.out.println("=== Way 4 - Method with parent type parameter ===");

        makeSound(new Dog("Rocky", "Poodle"));
        makeSound(new Cat("Luna", true));
        makeSound(new Dog("Max", "Bulldog"));
    }

    // This method accepts ANY Animal - Dog, Cat or any future animal
    // You do not need to write separate methods for Dog and Cat
    // One method handles ALL types - this is power of polymorphism
    // In Selenium - methods accept WebElement type - works for Button, Link etc
    public static void makeSound(Animal animal) {
        System.out.print("Animal name is " + animal.getName() + " and ");
        animal.sound(); // calls the right sound() based on actual object
    }

}


