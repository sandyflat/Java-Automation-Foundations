
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question5;

// APIResponse class represents the response received from an API call
// In real REST Assured - Response object has similar fields and methods
// This simulates what you will work with in REST Assured
public class APIResponse {
    
    // fields representing API response data
    private int statusCode;
    private String body;
    private String contentType;
    private long responseTime; // in milliseconds

    // Constructor 1 - basic response with just statusCode and body
    public APIResponse(int statusCode, String body) {
        this.statusCode = statusCode;
        this.body = body;
        this.contentType = "application/json"; // default
        this.responseTime = 0;
    }

    // Constructor 2 - full response with all fields
    public APIResponse(int statusCode,
                       String body,
                       String contentType,
                       long responseTime) {
        this.statusCode = statusCode;
        this.body = body;
        this.contentType = contentType;
        this.responseTime = responseTime;
    }

    // ── GETTERS ────────────────────────────────────────────────

    public int getStatusCode() {
        return statusCode;
    }

    public String getBody() {
        return body;
    }

    public String getContentType() {
        return contentType;
    }

    public long getResponseTime() {
        return responseTime;
    }

    // ── CORE VALIDATION METHOD ──────────────────────────────────

    // THIS IS THE KEY METHOD - asked in the question
    // validates if the API response is successful (status code 200)
    // throws InvalidResponseException if status code is NOT 200
    // In real REST Assured you use .statusCode(200) for this
    // But in custom frameworks you write validation like this
    public void validateResponse() throws InvalidResponseException {
        System.out.println("Validating API response...");
        System.out.println("Status Code  : " + statusCode);
        System.out.println("Response Body: " + body);

        if (statusCode != 200) {
            // build a detailed error message
            String errorMessage = buildErrorMessage(statusCode);

            // throw custom exception with all details
            // caller will catch this and handle it
            throw new InvalidResponseException(
                    errorMessage,
                    statusCode,
                    body
            );
        }

        // if we reach here - status code is 200 - response is valid
        System.out.println("✓ Response validation PASSED - Status 200 OK");
    }

    // ── ADVANCED VALIDATION METHODS ────────────────────────────

    // validate specific status code - not just 200
    // useful when you expect 201 Created or 204 No Content
    public void validateStatusCode(int expectedStatusCode)
            throws InvalidResponseException {
        System.out.println("Validating status code...");
        System.out.println("Expected : " + expectedStatusCode);
        System.out.println("Actual   : " + statusCode);

        if (statusCode != expectedStatusCode) {
            throw new InvalidResponseException(
                    "Status code mismatch! Expected "
                    + expectedStatusCode + " but got " + statusCode,
                    statusCode,
                    body
            );
        }
        System.out.println("✓ Status code validation PASSED");
    }

    // validate if body contains specific text
    // simulates REST Assured's .body(containsString("..."))
    public void validateBodyContains(String expectedText)
            throws InvalidResponseException {
        System.out.println("Validating response body contains : " + expectedText);

        if (body == null || !body.contains(expectedText)) {
            throw new InvalidResponseException(
                    "Response body does not contain expected text: "
                    + expectedText,
                    statusCode,
                    body
            );
        }
        System.out.println("✓ Body validation PASSED - found : " + expectedText);
    }

    // validate response time is within acceptable limit
    public void validateResponseTime(long maxAllowedTime)
            throws InvalidResponseException {
        System.out.println("Validating response time...");
        System.out.println("Max allowed  : " + maxAllowedTime + "ms");
        System.out.println("Actual time  : " + responseTime + "ms");

        if (responseTime > maxAllowedTime) {
            throw new InvalidResponseException(
                    "Response too slow! Expected under "
                    + maxAllowedTime + "ms but took " + responseTime + "ms",
                    statusCode,
                    body
            );
        }
        System.out.println("✓ Response time validation PASSED");
    }

    // validate content type
    public void validateContentType(String expectedContentType)
            throws InvalidResponseException {
        System.out.println("Validating content type...");
        System.out.println("Expected : " + expectedContentType);
        System.out.println("Actual   : " + contentType);

        if (!contentType.contains(expectedContentType)) {
            throw new InvalidResponseException(
                    "Content type mismatch! Expected "
                    + expectedContentType + " but got " + contentType,
                    statusCode,
                    body
            );
        }
        System.out.println("✓ Content type validation PASSED");
    }

    // print full response details - useful for debugging
    public void printResponse() {
        System.out.println("======= API Response =======");
        System.out.println("Status Code   : " + statusCode);
        System.out.println("Content Type  : " + contentType);
        System.out.println("Response Time : " + responseTime + "ms");
        System.out.println("Body          : " + body);
        System.out.println("============================");
    }

    // ── PRIVATE HELPER METHOD ───────────────────────────────────

    // builds descriptive error message based on status code
    // this is how real frameworks give meaningful error messages
    private String buildErrorMessage(int code) {
        switch (code) {
            case 400:
                return "Bad Request (400) - Request has invalid syntax or "
                        + "missing required fields";
            case 401:
                return "Unauthorized (401) - Authentication required. "
                        + "Check your token or credentials";
            case 403:
                return "Forbidden (403) - You do not have permission "
                        + "to access this resource";
            case 404:
                return "Not Found (404) - The requested resource "
                        + "does not exist on the server";
            case 409:
                return "Conflict (409) - Resource already exists "
                        + "or data conflict occurred";
            case 422:
                return "Unprocessable Entity (422) - Request body "
                        + "has validation errors";
            case 500:
                return "Internal Server Error (500) - Something "
                        + "went wrong on the server side";
            case 503:
                return "Service Unavailable (503) - Server is "
                        + "temporarily down or overloaded";
            default:
                return "Unexpected status code (" + code + ") - "
                        + "Expected 200 OK but got " + code;
        }
    }

}
