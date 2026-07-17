/*
Create two interfaces Flyable and Swimmable and a class Duck that implements 
both (practice multiple interface implementation since Java doesn't support 
multiple class inheritance).
*/
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question3;

public class DuckTest {
    
    public static void main(String[] args) {
        // ──────────────────────────────────────────
        // WAY 1 - Using Duck class reference directly
        // Duck can do EVERYTHING - fly, swim, quack
        // ──────────────────────────────────────────
        System.out.println("=== Way 1 - Duck class reference ===");

        Duck duck = new Duck("Donald", "White");
        duck.fly();        // from Flyable
        duck.swim();       // from Swimmable
        duck.quack();      // Duck's own method
        duck.showFlyingInfo();   // default method from Flyable
        duck.showSwimmingInfo(); // default method from Swimmable

        System.out.println("---");

        // ──────────────────────────────────────────
        // WAY 2 - Using Flyable interface reference
        // Can only access Flyable methods
        // Even though actual object is Duck (which can also swim)
        // Flyable reference only knows flying methods
        // ──────────────────────────────────────────
        System.out.println("=== Way 2 - Flyable interface reference ===");

        Flyable flyable = new Duck("Daffy", "Black");
        flyable.fly();
        flyable.land();
        flyable.showFlyingInfo();
        // flyable.swim();  // COMPILATION ERROR - Flyable doesn't know swim()
        // flyable.quack(); // COMPILATION ERROR - Flyable doesn't know quack()

        System.out.println("---");

        // ──────────────────────────────────────────
        // WAY 3 - Using Swimmable interface reference
        // Can only access Swimmable methods
        // ──────────────────────────────────────────
        System.out.println("=== Way 3 - Swimmable interface reference ===");

        Swimmable swimmable = new Duck("Huey", "Yellow");
        swimmable.swim();
        swimmable.dive();
        swimmable.showSwimmingInfo();
        // swimmable.fly();   // COMPILATION ERROR - Swimmable doesn't know fly()
        // swimmable.quack(); // COMPILATION ERROR - Swimmable doesn't know quack()

        System.out.println("---");

        // ──────────────────────────────────────────
        // WAY 4 - Eagle only flies, Fish only swims
        // ──────────────────────────────────────────
        System.out.println("=== Way 4 - Eagle and Fish ===");

        Eagle eagle = new Eagle("Bald Eagle");
        eagle.fly();
        eagle.land();
        // eagle.swim(); // COMPILATION ERROR - Eagle is not Swimmable

        System.out.println("---");

        Fish fish = new Fish("Nemo");
        fish.swim();
        fish.dive();
        // fish.fly(); // COMPILATION ERROR - Fish is not Flyable

        System.out.println("---");

        // ──────────────────────────────────────────
        // WAY 5 - Polymorphism with interface arrays
        // Most powerful use - process only flying creatures
        // Works for Eagle AND Duck - both implement Flyable
        // ──────────────────────────────────────────
        System.out.println("=== Way 5 - Array of Flyable creatures ===");

        // array of Flyable - Eagle and Duck both qualify
        Flyable[] flyingCreatures = new Flyable[3];
        flyingCreatures[0] = new Eagle("Golden Eagle");
        flyingCreatures[1] = new Duck("Dewey", "Brown");
        flyingCreatures[2] = new Eagle("Hawk");

        // loop and make all creatures fly
        // does not matter if Eagle or Duck - just call fly()
        for (Flyable creature : flyingCreatures) {
            creature.fly();
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // WAY 6 - Method accepting interface type parameter
        // This is the most common pattern in real frameworks
        // ──────────────────────────────────────────
        System.out.println("=== Way 6 - Method with interface parameter ===");

        makeItFly(new Eagle("Eagle 1"));
        makeItFly(new Duck("Duck 1", "Green"));

        makeItSwim(new Fish("Fish 1"));
        makeItSwim(new Duck("Duck 2", "Blue"));

        System.out.println("---");

        // ──────────────────────────────────────────
        // WAY 7 - instanceof check before casting
        // Check which interfaces an object implements
        // ──────────────────────────────────────────
        System.out.println("=== Way 7 - instanceof check ===");

        // create array of objects - mixed types
        Object[] creatures = {
            new Duck("Donald", "White"),
            new Eagle("Eagle"),
            new Fish("Nemo")
        };

        for (Object creature : creatures) {
            if (creature instanceof Flyable) {
                System.out.println(creature.getClass().getSimpleName()
                        + " can FLY");
            }
            if (creature instanceof Swimmable) {
                System.out.println(creature.getClass().getSimpleName()
                        + " can SWIM");
            }
        }
    }

    // method accepts any Flyable - Eagle, Duck, or any future flyable class
    public static void makeItFly(Flyable creature) {
        System.out.println("Making creature fly...");
        creature.fly();
    }

    // method accepts any Swimmable - Fish, Duck, or any future swimmable class
    public static void makeItSwim(Swimmable creature) {
        System.out.println("Making creature swim...");
        creature.swim();
    }

}
