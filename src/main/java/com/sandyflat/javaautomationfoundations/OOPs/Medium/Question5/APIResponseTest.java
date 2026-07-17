/*
Create a class APIResponse with fields statusCode, body. Create a method 
validateResponse() that throws a custom exception InvalidResponseException 
if statusCode is not 200 (practice custom exception with OOPs).
*/
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question5;

public class APIResponseTest {
    
    public static void main(String[] args) {
        // ──────────────────────────────────────────
        // SCENARIO 1 - Happy Path - Status 200
        // API returns success - no exception thrown
        // ──────────────────────────────────────────
        System.out.println("=== Scenario 1 - Happy Path (200 OK) ===");

        APIResponse successResponse = new APIResponse(
                200,
                "{\"id\": 1, \"name\": \"Sandip\", \"email\": \"sandip@test.com\"}",
                "application/json",
                245
        );

        successResponse.printResponse();

        try {
            successResponse.validateResponse();
            System.out.println("Test PASSED - API returned 200 OK");
        } catch (InvalidResponseException e) {
            System.out.println("Test FAILED - " + e.getMessage());
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // SCENARIO 2 - 404 Not Found
        // API returns 404 - exception is thrown and caught
        // ──────────────────────────────────────────
        System.out.println("=== Scenario 2 - 404 Not Found ===");

        APIResponse notFoundResponse = new APIResponse(
                404,
                "{\"error\": \"User not found\"}",
                "application/json",
                120
        );

        notFoundResponse.printResponse();

        try {
            notFoundResponse.validateResponse(); // throws exception
            System.out.println("Test PASSED");   // this line never runs
        } catch (InvalidResponseException e) {
            // we catch the custom exception here
            System.out.println("Test FAILED as expected!");
            System.out.println("Exception caught : " + e.getMessage());
            System.out.println("Failed Status Code : " + e.getStatusCode());
            System.out.println("Failed Response Body : " + e.getResponseBody());
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // SCENARIO 3 - 500 Internal Server Error
        // ──────────────────────────────────────────
        System.out.println("=== Scenario 3 - 500 Internal Server Error ===");

        APIResponse serverErrorResponse = new APIResponse(
                500,
                "{\"error\": \"Internal server error occurred\"}",
                "application/json",
                890
        );

        serverErrorResponse.printResponse();

        try {
            serverErrorResponse.validateResponse();
        } catch (InvalidResponseException e) {
            System.out.println("Test FAILED - Server error detected!");
            System.out.println("Exception : " + e.getMessage());
            System.out.println("Full exception details : ");
            System.out.println(e.toString());
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // SCENARIO 4 - 401 Unauthorized
        // ──────────────────────────────────────────
        System.out.println("=== Scenario 4 - 401 Unauthorized ===");

        APIResponse unauthorizedResponse = new APIResponse(
                401,
                "{\"error\": \"Invalid token\"}",
                "application/json",
                98
        );

        try {
            unauthorizedResponse.validateResponse();
        } catch (InvalidResponseException e) {
            System.out.println("Test FAILED - Authentication error!");
            System.out.println("Exception : " + e.getMessage());
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // SCENARIO 5 - Multiple validations chained
        // Validate status code AND body AND response time
        // This is how real test methods look in REST Assured frameworks
        // ──────────────────────────────────────────
        System.out.println("=== Scenario 5 - Multiple Validations ===");

        APIResponse fullValidationResponse = new APIResponse(
                200,
                "{\"id\": 1, \"name\": \"Sandip\", \"status\": \"active\"}",
                "application/json",
                300
        );

        fullValidationResponse.printResponse();

        try {
            // validate status code
            fullValidationResponse.validateResponse();

            // validate body contains specific text
            fullValidationResponse.validateBodyContains("Sandip");
            fullValidationResponse.validateBodyContains("active");

            // validate response time under 500ms
            fullValidationResponse.validateResponseTime(500);

            // validate content type
            fullValidationResponse.validateContentType("application/json");

            System.out.println("All validations PASSED!");

        } catch (InvalidResponseException e) {
            System.out.println("Validation FAILED : " + e.getMessage());
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // SCENARIO 6 - Body validation failure
        // Status 200 but body does not have expected text
        // ──────────────────────────────────────────
        System.out.println("=== Scenario 6 - Body Validation Failure ===");

        APIResponse wrongBodyResponse = new APIResponse(
                200,
                "{\"id\": 1, \"name\": \"Unknown\", \"status\": \"inactive\"}",
                "application/json",
                200
        );

        try {
            wrongBodyResponse.validateResponse();  // passes - status is 200
            wrongBodyResponse.validateBodyContains("Sandip"); // FAILS - not in body
        } catch (InvalidResponseException e) {
            System.out.println("Body validation FAILED : " + e.getMessage());
            System.out.println("Actual Body : " + wrongBodyResponse.getBody());
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // SCENARIO 7 - finally block
        // finally ALWAYS runs whether exception thrown or not
        // In real frameworks - used to close connections, log results
        // ──────────────────────────────────────────
        System.out.println("=== Scenario 7 - finally block ===");

        APIResponse anyResponse = new APIResponse(
                503,
                "{\"error\": \"Service unavailable\"}",
                "application/json",
                5000
        );

        try {
            anyResponse.validateResponse(); // throws exception
            System.out.println("Test PASSED");
        } catch (InvalidResponseException e) {
            System.out.println("Test FAILED : " + e.getMessage());
        } finally {
            // this block ALWAYS runs - exception or no exception
            // in real frameworks used for cleanup
            // closing HTTP connections, logging test result etc
            System.out.println("finally block - always runs!");
            System.out.println("Cleaning up resources...");
            System.out.println("Logging test result to report...");
            System.out.println("Test execution completed.");
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // SCENARIO 8 - using a method to run tests
        // This shows how real test methods look
        // ──────────────────────────────────────────
        System.out.println("=== Scenario 8 - Test method pattern ===");

        runApiTest("Get User API",
                new APIResponse(200,
                        "{\"id\":1,\"name\":\"Sandip\"}",
                        "application/json", 180));

        runApiTest("Get Product API",
                new APIResponse(404,
                        "{\"error\":\"Product not found\"}",
                        "application/json", 95));

        runApiTest("Create User API",
                new APIResponse(500,
                        "{\"error\":\"Database error\"}",
                        "application/json", 2000));
    }

    // reusable test method - shows how real API tests are structured
    // accepts APIResponse and validates it
    // logs pass or fail result clearly
    public static void runApiTest(String testName, APIResponse response) {
        System.out.println("Running test : " + testName);
        response.printResponse();

        try {
            response.validateResponse();
            System.out.println("✓ TEST PASSED : " + testName);
        } catch (InvalidResponseException e) {
            System.out.println("✗ TEST FAILED : " + testName);
            System.out.println("  Reason      : " + e.getMessage());
            System.out.println("  Status Code : " + e.getStatusCode());
        } finally {
            System.out.println("  Test completed : " + testName);
            System.out.println("---");
        }
    }

}
