
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question5;

// Driver class
// In AGGREGATION - Driver exists INDEPENDENTLY of Car
// Driver is created OUTSIDE Car and passed to Car
// Driver can drive multiple cars
// Driver exists before car and after car is gone
// Driver has own life, own address, own license
public class Driver {
    
    // Driver fields - Driver has own independent identity
    private String name;
    private int age;
    private String licenseNumber;
    private String licenseType;    // LMV, HMV etc
    private int experienceYears;
    private boolean hasValidLicense;

    // Driver is created independently - not inside any Car
    public Driver(String name,
                  int age,
                  String licenseNumber,
                  String licenseType,
                  int experienceYears) {
        this.name             = name;
        this.age              = age;
        this.licenseNumber    = licenseNumber;
        this.licenseType      = licenseType;
        this.experienceYears  = experienceYears;
        this.hasValidLicense  = true;
        System.out.println("Driver created : " + name
                + " | License : " + licenseNumber);
    }

    // driver actions
    public void drive(String vehicleName) {
        if (!hasValidLicense) {
            System.out.println(name + " cannot drive - invalid license!");
            return;
        }
        System.out.println(name + " is driving " + vehicleName);
        System.out.println("Experience : " + experienceYears + " years");
    }

    public void park(String vehicleName) {
        System.out.println(name + " parked " + vehicleName + " safely.");
    }

    public void exitCar() {
        // driver exists even after leaving car - this is aggregation
        System.out.println(name
                + " has exited the car. Driver still exists independently!");
    }

    public void suspendLicense() {
        hasValidLicense = false;
        System.out.println(name + "'s license has been suspended!");
    }

    // getters
    public String getName()          { return name; }
    public int getAge()              { return age; }
    public String getLicenseNumber() { return licenseNumber; }
    public String getLicenseType()   { return licenseType; }
    public int getExperienceYears()  { return experienceYears; }
    public boolean hasValidLicense() { return hasValidLicense; }

    public void printDriverInfo() {
        System.out.println("  Driver Info :");
        System.out.println("    Name        : " + name);
        System.out.println("    Age         : " + age);
        System.out.println("    License No  : " + licenseNumber);
        System.out.println("    License Type: " + licenseType);
        System.out.println("    Experience  : " + experienceYears + " years");
        System.out.println("    Valid Lic.  : " + hasValidLicense);
    }

}
