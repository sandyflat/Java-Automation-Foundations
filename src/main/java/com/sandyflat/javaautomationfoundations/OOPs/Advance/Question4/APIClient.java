
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question4;

// APIClient simulates sending HTTP requests
// Uses RequestBuilder to build requests
// then "sends" them (simulated, no real HTTP here)
// In real code this would use HttpClient or REST Assured
// to actually send the request over network
public class APIClient {
    
    private String baseUrl;

    public APIClient(String baseUrl) {
        this.baseUrl = baseUrl;
        System.out.println("APIClient initialized with base URL : " + baseUrl);
    }

    // simulate sending a GET request
    // real code: given().when().get(endpoint)
    public void get(String endpoint, String authToken) {
        System.out.println("=== Sending GET Request ===");

        Request request = new RequestBuilder()
                .setUrl(baseUrl + endpoint)
                .setMethod("GET")
                .setAuthToken(authToken)
                .asJson()
                .setTimeout(5000)
                .build();

        request.printRequest();
        simulateSend(request);
    }

    // simulate sending GET with query params
    public void getWithParams(String endpoint,
                              String authToken,
                              String page,
                              String size) {
        System.out.println("=== Sending GET with Query Params ===");

        Request request = new RequestBuilder()
                .setUrl(baseUrl + endpoint)
                .setMethod("GET")
                .setAuthToken(authToken)
                .asJson()
                .addQueryParam("page", page)
                .addQueryParam("size", size)
                .addQueryParam("sort", "name")
                .setTimeout(5000)
                .build();

        request.printRequest();
        simulateSend(request);
    }

    // simulate sending a POST request with body
    // real REST Assured:
    // given().contentType("application/json")
    //        .body(requestBody)
    //        .when().post(endpoint)
    public void post(String endpoint,
                     String authToken,
                     String requestBody) {
        System.out.println("=== Sending POST Request ===");

        Request request = new RequestBuilder()
                .setUrl(baseUrl + endpoint)
                .setMethod("POST")
                .setAuthToken(authToken)
                .asJson()
                .setBody(requestBody)
                .setHeader("X-Request-ID", "req_12345")
                .setTimeout(10000)
                .build();

        request.printRequest();
        simulateSend(request);
    }

    // simulate sending a PUT request
    public void put(String endpoint,
                    String authToken,
                    String requestBody) {
        System.out.println("=== Sending PUT Request ===");

        Request request = new RequestBuilder()
                .setUrl(baseUrl + endpoint)
                .setMethod("PUT")
                .setAuthToken(authToken)
                .asJson()
                .setBody(requestBody)
                .setTimeout(10000)
                .build();

        request.printRequest();
        simulateSend(request);
    }

    // simulate sending a DELETE request
    public void delete(String endpoint, String authToken) {
        System.out.println("=== Sending DELETE Request ===");

        Request request = new RequestBuilder()
                .setUrl(baseUrl + endpoint)
                .setMethod("DELETE")
                .setAuthToken(authToken)
                .asJson()
                .setTimeout(5000)
                .build();

        request.printRequest();
        simulateSend(request);
    }

    // simulates actually sending the request
    // in real code this would use HttpClient or REST Assured
    private void simulateSend(Request request) {
        System.out.println("Sending " + request.getMethod()
                + " request to : " + request.getUrl());
        System.out.println("Request sent successfully!");
        System.out.println("Waiting for response...");
        System.out.println("Response received : 200 OK (simulated)");
        System.out.println("---");
    }

}
