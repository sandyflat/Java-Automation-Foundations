/*
Create a class RequestBuilder that uses method chaining (return this from each 
method) to build an object step by step, like: new RequestBuilder().setUrl("...")
.setMethod("GET").setHeader("...").build(); (this is exactly how REST Assured's 
given().when().then() works internally).
*/
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question4;

import java.util.HashMap;
import java.util.Map;

public class RequestBuilderTest {
    
    public static void main(String[] args) {
        
        // ──────────────────────────────────────────
        // EXAMPLE 1 - Simple GET request
        // Basic method chaining - most simple use
        // ──────────────────────────────────────────
        System.out.println("=== Example 1 - Simple GET Request ===");

        Request getRequest = new RequestBuilder()
                .setUrl("https://api.example.com/users")
                .setMethod("GET")
                .setHeader("Authorization", "Bearer token123")
                .setHeader("Accept", "application/json")
                .build();

        getRequest.printRequest();
        System.out.println("---");

        // ──────────────────────────────────────────
        // EXAMPLE 2 - POST request with body
        // Creating a new user via POST
        // ──────────────────────────────────────────
        System.out.println("=== Example 2 - POST Request with Body ===");

        String requestBody = "{"
                + "\"name\": \"Sandip Sharma\","
                + "\"email\": \"sandip@test.com\","
                + "\"role\": \"tester\""
                + "}";

        Request postRequest = new RequestBuilder()
                .setUrl("https://api.example.com/users")
                .setMethod("POST")
                .setAuthToken("eyJhbGciOiJIUzI1NiJ9.token")
                .asJson()
                .setBody(requestBody)
                .setTimeout(10000)
                .setHeader("X-Request-ID", "req_abc123")
                .setHeader("X-Client-Version", "2.0")
                .build();

        postRequest.printRequest();
        System.out.println("---");

        // ──────────────────────────────────────────
        // EXAMPLE 3 - GET with Query Parameters
        // Paginated list with filters
        // ──────────────────────────────────────────
        System.out.println("=== Example 3 - GET with Query Params ===");

        Request pagedRequest = new RequestBuilder()
                .setUrl("https://api.example.com/users")
                .setMethod("GET")
                .setAuthToken("token_xyz_789")
                .asJson()
                .addQueryParam("page", "1")
                .addQueryParam("size", "10")
                .addQueryParam("sort", "name")
                .addQueryParam("role", "tester")
                .setTimeout(5000)
                .build();

        pagedRequest.printRequest();
        System.out.println("---");

        // ──────────────────────────────────────────
        // EXAMPLE 4 - PUT request to update resource
        // ──────────────────────────────────────────
        System.out.println("=== Example 4 - PUT Request ===");

        String updateBody = "{"
                + "\"name\": \"Sandip Sharma Updated\","
                + "\"email\": \"sandip.updated@test.com\""
                + "}";

        Request putRequest = new RequestBuilder()
                .setUrl("https://api.example.com/users/101")
                .setMethod("PUT")
                .setAuthToken("bearer_token_abc")
                .asJson()
                .setBody(updateBody)
                .setTimeout(8000)
                .setFollowRedirects(false)
                .build();

        putRequest.printRequest();
        System.out.println("---");

        // ──────────────────────────────────────────
        // EXAMPLE 5 - DELETE request
        // ──────────────────────────────────────────
        System.out.println("=== Example 5 - DELETE Request ===");

        Request deleteRequest = new RequestBuilder()
                .setUrl("https://api.example.com/users/101")
                .setMethod("DELETE")
                .setAuthToken("bearer_token_abc")
                .asJson()
                .setTimeout(5000)
                .build();

        deleteRequest.printRequest();
        System.out.println("---");

        // ──────────────────────────────────────────
        // EXAMPLE 6 - Multiple headers via Map
        // Setting a common set of headers at once
        // ──────────────────────────────────────────
        System.out.println("=== Example 6 - Multiple Headers via Map ===");

        Map<String, String> commonHeaders = new HashMap<>();
        commonHeaders.put("Authorization", "Bearer token_map");
        commonHeaders.put("Content-Type", "application/json");
        commonHeaders.put("Accept", "application/json");
        commonHeaders.put("X-API-Version", "v2");
        commonHeaders.put("X-Client-ID", "automation-client");

        Request multiHeaderRequest = new RequestBuilder()
                .setUrl("https://api.example.com/products")
                .setMethod("GET")
                .setHeaders(commonHeaders)
                .addQueryParam("category", "electronics")
                .addQueryParam("inStock", "true")
                .build();

        multiHeaderRequest.printRequest();
        System.out.println("---");

        // ──────────────────────────────────────────
        // EXAMPLE 7 - Using APIClient class
        // More realistic usage - hides builder inside client
        // This is how real frameworks are structured
        // ──────────────────────────────────────────
        System.out.println("=== Example 7 - Using APIClient ===");

        APIClient client = new APIClient("https://api.example.com");

        // GET request via client
        client.get("/users/1", "token_client_123");

        // GET with params
        client.getWithParams("/users", "token_client_123", "1", "10");

        // POST request
        client.post("/users", "token_client_123",
                "{\"name\":\"Test User\",\"email\":\"test@test.com\"}");

        // PUT request
        client.put("/users/1", "token_client_123",
                "{\"name\":\"Updated User\"}");

        // DELETE request
        client.delete("/users/1", "token_client_123");

        System.out.println("---");

        // ──────────────────────────────────────────
        // EXAMPLE 8 - Reusing builder with reset()
        // Build multiple requests from same builder
        // ──────────────────────────────────────────
        System.out.println("=== Example 8 - Reusing Builder ===");

        RequestBuilder reusableBuilder = new RequestBuilder();

        // build first request
        Request req1 = reusableBuilder
                .setUrl("https://api.example.com/login")
                .setMethod("POST")
                .asJson()
                .setBody("{\"username\":\"sandip\",\"password\":\"pass\"}")
                .build();

        System.out.println("Request 1 built : " + req1.getUrl());
        System.out.println("---");

        // reset and build second request with same builder
        Request req2 = reusableBuilder
                .reset()
                .setUrl("https://api.example.com/users")
                .setMethod("GET")
                .setAuthToken("token_after_login")
                .asJson()
                .addQueryParam("active", "true")
                .build();

        System.out.println("Request 2 built : " + req2.getUrl());
        System.out.println("---");

        // ──────────────────────────────────────────
        // EXAMPLE 9 - Validation - missing URL
        // build() validates before creating Request
        // ──────────────────────────────────────────
        System.out.println("=== Example 9 - Validation Error ===");

        try {
            Request invalidRequest = new RequestBuilder()
                    .setMethod("GET")
                    // setUrl() is missing - should throw error
                    .build();
        } catch (IllegalStateException e) {
            System.out.println("Caught validation error : " + e.getMessage());
            System.out.println("Builder correctly prevented invalid request!");
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // EXAMPLE 10 - toString() to see builder state
        // Useful for debugging before calling build()
        // ──────────────────────────────────────────
        System.out.println("=== Example 10 - Builder State (toString) ===");

        RequestBuilder builderState = new RequestBuilder()
                .setUrl("https://api.example.com/test")
                .setMethod("POST")
                .setAuthToken("debug_token")
                .asJson()
                .setBody("{\"key\":\"value\"}");

        // print builder state before building
        System.out.println(builderState.toString());

        // now build
        Request builtRequest = builderState.build();
        builtRequest.printRequest();

        System.out.println("---");

        // ──────────────────────────────────────────
        // COMPARISON - REST Assured vs RequestBuilder
        // Shows they are same concept
        // ──────────────────────────────────────────
        System.out.println("=== REST Assured vs RequestBuilder Comparison ===");
        System.out.println();
        System.out.println("REST Assured (real framework):");
        System.out.println("given()");
        System.out.println("    .baseUri(\"https://api.example.com\")");
        System.out.println("    .header(\"Authorization\", \"Bearer token\")");
        System.out.println("    .contentType(\"application/json\")");
        System.out.println("    .body(\"{\\\"name\\\":\\\"Sandip\\\"}\")");
        System.out.println(".when()");
        System.out.println("    .post(\"/users\")");
        System.out.println(".then()");
        System.out.println("    .statusCode(201);");
        System.out.println();
        System.out.println("Our RequestBuilder (same concept):");
        System.out.println("new RequestBuilder()");
        System.out.println("    .setUrl(\"https://api.example.com/users\")");
        System.out.println("    .setMethod(\"POST\")");
        System.out.println("    .setAuthToken(\"token\")");
        System.out.println("    .asJson()");
        System.out.println("    .setBody(\"{\\\"name\\\":\\\"Sandip\\\"}\")");
        System.out.println("    .build();");
        System.out.println();
        System.out.println("Same pattern. Same concept. Different names.");
    }

}
