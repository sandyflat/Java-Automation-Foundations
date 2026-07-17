/*
Create an abstract class BaseTest with a method setup() (concrete, common logic)
and an abstract method runTest(). Create two subclasses LoginTest and SignupTest
implementing runTest() differently (practice Template Method-like structure 
using abstraction — common pattern in TestNG-based frameworks).
*/
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question3;

public class BaseTestMain {
    
    public static void main(String[] args) {
        
        // ──────────────────────────────────────────
        // RUNNING INDIVIDUAL TESTS
        // Each test runs setup → runTest → teardown
        // automatically through executeTest()
        // ──────────────────────────────────────────
        System.out.println("████████████████████████████████████████");
        System.out.println("███       RUNNING TEST SUITE          ███");
        System.out.println("████████████████████████████████████████");
        System.out.println();

        // ── Test 1 - Login Test ──────────────────
        System.out.println("════════════════════════════════════════");
        System.out.println("TEST 1 : Login Test");
        System.out.println("════════════════════════════════════════");

        // create LoginTest object - pass test data
        LoginTest loginTest = new LoginTest(
                "sandip@test.com",
                "password123",
                "Chrome"
        );

        // executeTest() calls setup → runTest → teardown automatically
        // this is the TEMPLATE in action
        loginTest.executeTest();

        System.out.println();

        // ── Test 2 - Signup Test ─────────────────
        System.out.println("════════════════════════════════════════");
        System.out.println("TEST 2 : Signup Test");
        System.out.println("════════════════════════════════════════");

        SignupTest signupTest = new SignupTest(
                "Sandip",
                "Sharma",
                "sandip@test.com",
                "securepass123",
                "Firefox"
        );

        signupTest.executeTest();

        System.out.println();

        // ── Test 3 - Forgot Password Test ────────
        System.out.println("════════════════════════════════════════");
        System.out.println("TEST 3 : Forgot Password Test");
        System.out.println("════════════════════════════════════════");

        ForgotPasswordTest forgotTest = new ForgotPasswordTest(
                "sandip@test.com",
                "Chrome"
        );

        forgotTest.executeTest();

        System.out.println();

        // ──────────────────────────────────────────
        // POLYMORPHISM WITH BASETEST
        // Store all tests in BaseTest array
        // Call executeTest() on each - polymorphism decides
        // which runTest() to call
        // This is how TestNG test runner works internally
        // It holds all @Test methods and runs them one by one
        // ──────────────────────────────────────────
        System.out.println("════════════════════════════════════════");
        System.out.println("RUNNING ALL TESTS via BaseTest array");
        System.out.println("════════════════════════════════════════");

        // BaseTest array - polymorphism
        // holds different test objects using parent reference
        BaseTest[] testSuite = new BaseTest[3];
        testSuite[0] = new LoginTest(
                "admin@test.com", "admin123", "Chrome");
        testSuite[1] = new SignupTest(
                "Ram", "Sharma",
                "ram@test.com", "pass123", "Chrome");
        testSuite[2] = new ForgotPasswordTest(
                "admin@test.com", "Firefox");

        // run all tests in loop
        // polymorphism - each test's OWN runTest() is called
        // LoginTest.runTest(), SignupTest.runTest(),
        // ForgotPasswordTest.runTest()
        // all from the same loop
        int totalTests = testSuite.length;
        int passedTests = 0;
        int failedTests = 0;

        for (int i = 0; i < testSuite.length; i++) {
            System.out.println();
            System.out.println("Running test " + (i + 1)
                    + " of " + totalTests + " : "
                    + testSuite[i].testName);
            testSuite[i].executeTest(); // polymorphism here

            if (testSuite[i].testPassed) {
                passedTests++;
            } else {
                failedTests++;
            }
        }

        // print final suite summary
        System.out.println();
        System.out.println("████████████████████████████████████████");
        System.out.println("███        TEST SUITE SUMMARY         ███");
        System.out.println("████████████████████████████████████████");
        System.out.println("Total Tests  : " + totalTests);
        System.out.println("Passed       : " + passedTests);
        System.out.println("Failed       : " + failedTests);
        System.out.println("Pass Rate    : "
                + (passedTests * 100 / totalTests) + "%");
        System.out.println("████████████████████████████████████████");
    }

}
