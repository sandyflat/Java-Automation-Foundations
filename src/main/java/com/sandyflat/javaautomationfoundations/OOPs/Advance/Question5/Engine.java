
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question5;

// Engine class
// In COMPOSITION - Engine cannot exist without Car
// Engine is created INSIDE Car constructor
// Engine's lifecycle is completely controlled by Car
// When Car object is garbage collected - Engine goes with it
// Nobody creates Engine independently outside
public class Engine {
    
    // Engine fields
    private String engineType;      // petrol, diesel, electric
    private int horsepower;
    private double displacement;    // engine size in liters
    private boolean isRunning;
    private int rpm;                // revolutions per minute

    // constructor - called from INSIDE Car
    // note: this constructor will only be called by Car class
    // nobody outside creates Engine directly
    public Engine(String engineType,
                  int horsepower,
                  double displacement) {
        this.engineType   = engineType;
        this.horsepower   = horsepower;
        this.displacement = displacement;
        this.isRunning    = false;
        this.rpm          = 0;
        System.out.println("  Engine created : "
                + engineType + " | "
                + horsepower + "hp | "
                + displacement + "L");
    }

    // engine actions
    public void start() {
        isRunning = true;
        rpm = 800; // idle RPM
        System.out.println("  Engine started - RPM : " + rpm);
    }

    public void accelerate(int additionalRpm) {
        if (!isRunning) {
            System.out.println("  Cannot accelerate - engine not running!");
            return;
        }
        rpm += additionalRpm;
        System.out.println("  Engine accelerating - RPM : " + rpm);
    }

    public void stop() {
        isRunning = false;
        rpm = 0;
        System.out.println("  Engine stopped.");
    }

    // getters
    public String getEngineType() { return engineType; }
    public int getHorsepower()    { return horsepower; }
    public double getDisplacement() { return displacement; }
    public boolean isRunning()    { return isRunning; }
    public int getRpm()           { return rpm; }

    public void printEngineStatus() {
        System.out.println("  Engine Status :");
        System.out.println("    Type        : " + engineType);
        System.out.println("    Horsepower  : " + horsepower + "hp");
        System.out.println("    Displacement: " + displacement + "L");
        System.out.println("    Running     : " + isRunning);
        System.out.println("    RPM         : " + rpm);
    }

}
