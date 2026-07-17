/*
Create a class TestConfig using the concept of a static field and method, 
where the static field stores the base URL (similar to config used in 
API/Selenium frameworks), and a static method returns it without creating an object.
*/
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question2;

public class TestConfigMain {
    
    public static void main(String[] args) {
        
        // ──────────────────────────────────────────
        // ACCESSING STATIC FIELDS AND METHODS
        // No object creation needed - use class name directly
        // ──────────────────────────────────────────
        System.out.println("=== Accessing static methods directly ===");

        // calling static method using class name - no object needed
        System.out.println("Base URL    : " + TestConfig.getBaseUrl());
        System.out.println("Full URL    : " + TestConfig.getFullApiUrl());
        System.out.println("UI URL      : " + TestConfig.getUiBaseUrl());
        System.out.println("Environment : " + TestConfig.getEnvironment());
        System.out.println("Browser     : " + TestConfig.getBrowser());
        System.out.println("Timeout     : " + TestConfig.getDefaultTimeout());

        System.out.println("---");

        // print all config at once - useful before running test suite
        TestConfig.printAllConfig();

        System.out.println("---");
        
        // ──────────────────────────────────────────
        // RUNNING TESTS - BOTH USE SAME STATIC CONFIG
        // ──────────────────────────────────────────
        System.out.println("=== Running tests using TestConfig ===");

        LoginTest loginTest = new LoginTest();
        loginTest.runTest();

        System.out.println("---");

        SignupTest signupTest = new SignupTest();
        signupTest.runTest();

        System.out.println("---");
        
        // ──────────────────────────────────────────
        // SWITCHING ENVIRONMENT DYNAMICALLY
        // Change once - ALL tests get new URL automatically
        // ──────────────────────────────────────────
        System.out.println("=== Switching environment to production ===");
        TestConfig.setEnvironment("production");

        System.out.println("---");

        // now both tests will use production URL automatically
        System.out.println("After switching - Login test uses : "
                + TestConfig.getFullApiUrl());
        System.out.println("After switching - Signup test uses : "
                + TestConfig.getFullApiUrl());

        System.out.println("---");
        
        // ──────────────────────────────────────────
        // IMPORTANT - static field is SHARED
        // changing it affects everyone who uses it
        // ──────────────────────────────────────────
        System.out.println("=== Proving static field is shared ===");

        // switch to dev environment
        TestConfig.setEnvironment("dev");
        System.out.println("LoginTest sees  : " + TestConfig.getBaseUrl());
        System.out.println("SignupTest sees : " + TestConfig.getBaseUrl());
        // both see same URL because static field is shared
        // there is only ONE copy of static field in memory
    }

}
