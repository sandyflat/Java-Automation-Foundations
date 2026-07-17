
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question4;

// RequestBuilder builds a Request object step by step

import java.util.HashMap;
import java.util.Map;

// using METHOD CHAINING - each method returns 'this'
// so methods can be chained one after another
//
// This is EXACTLY how REST Assured works internally:
// given()          → returns RequestSpecification (like RequestBuilder)
// .header()        → returns same RequestSpecification (return this)
// .contentType()   → returns same RequestSpecification (return this)
// .when().get()    → sends the request (like our build() + execute())
// .then()          → validates response
public class RequestBuilder {
    
    // ── FIELDS to build up gradually ────────────────────────────
    // these are NOT final here - they get set step by step
    // only after build() is called do they become final in Request
    private String url;
    private String method;
    private Map<String, String> headers;
    private Map<String, String> queryParams;
    private String body;
    private int timeout;
    private boolean followRedirects;
    private String contentType;
    private String authToken;

    // ── CONSTRUCTOR - sets sensible defaults ─────────────────────
    // when you do new RequestBuilder() - these defaults are set
    // so if you forget to set something - it has a reasonable default
    public RequestBuilder() {
        this.headers         = new HashMap<>();
        this.queryParams     = new HashMap<>();
        this.method          = "GET";            // default method
        this.timeout         = 30000;            // default 30 seconds
        this.followRedirects = true;             // default follow redirects
        this.contentType     = "application/json"; // default content type
        this.body            = "";
        this.authToken       = "";
        this.url             = "";
    }

    // ── METHOD CHAINING METHODS ──────────────────────────────────
    // EVERY method below returns 'this' - THE KEY TO METHOD CHAINING
    // 'this' = current RequestBuilder object
    // returning 'this' allows the next method to be called
    // on the same object immediately after

    // set the URL of the request
    // in REST Assured: .baseUri("https://api.example.com")
    public RequestBuilder setUrl(String url) {
        this.url = url;
        return this; // returns same object - enables chaining
    }

    // set HTTP method (GET, POST, PUT, DELETE, PATCH)
    // in REST Assured: .when().get() or .when().post()
    public RequestBuilder setMethod(String method) {
        this.method = method.toUpperCase(); // always uppercase
        return this;
    }

    // add a single header
    // in REST Assured: .header("Authorization", "Bearer token")
    public RequestBuilder setHeader(String key, String value) {
        this.headers.put(key, value);
        return this; // returns this - chain continues
    }

    // add multiple headers at once from a Map
    // useful when you have a standard set of headers
    public RequestBuilder setHeaders(Map<String, String> headers) {
        this.headers.putAll(headers);
        return this;
    }

    // set Authorization header with Bearer token
    // in REST Assured: .auth().oauth2("token")
    // or .header("Authorization", "Bearer token")
    public RequestBuilder setAuthToken(String token) {
        this.authToken = token;
        this.headers.put("Authorization", "Bearer " + token);
        return this;
    }

    // add a query parameter to the URL
    // in REST Assured: .queryParam("page", "1")
    // example: https://api.example.com/users?page=1&size=10
    public RequestBuilder addQueryParam(String key, String value) {
        this.queryParams.put(key, value);
        return this;
    }

    // set the request body (for POST, PUT, PATCH requests)
    // in REST Assured: .body("{\"name\":\"Sandip\"}")
    public RequestBuilder setBody(String body) {
        this.body = body;
        return this;
    }

    // set content type header
    // in REST Assured: .contentType("application/json")
    public RequestBuilder setContentType(String contentType) {
        this.contentType = contentType;
        this.headers.put("Content-Type", contentType);
        return this;
    }

    // set request timeout in milliseconds
    public RequestBuilder setTimeout(int timeoutMs) {
        this.timeout = timeoutMs;
        return this;
    }

    // set whether to follow HTTP redirects
    public RequestBuilder setFollowRedirects(boolean follow) {
        this.followRedirects = follow;
        return this;
    }

    // set Accept header - what response format you expect
    // in REST Assured: .accept("application/json")
    public RequestBuilder setAccept(String acceptType) {
        this.headers.put("Accept", acceptType);
        return this;
    }

    // shortcut for JSON content type and accept
    // common pattern - set both at once
    public RequestBuilder asJson() {
        this.contentType = "application/json";
        this.headers.put("Content-Type", "application/json");
        this.headers.put("Accept", "application/json");
        return this;
    }

    // validate before building
    // check all required fields are set
    private void validate() {
        if (url == null || url.isEmpty()) {
            throw new IllegalStateException(
                    "URL is required. Call setUrl() before build()");
        }
        if (method == null || method.isEmpty()) {
            throw new IllegalStateException(
                    "HTTP Method is required. Call setMethod() before build()");
        }

        // for POST and PUT - body is usually required
        if ((method.equals("POST") || method.equals("PUT"))
                && (body == null || body.isEmpty())) {
            System.out.println("Warning: No body set for "
                    + method + " request. Is this intentional?");
        }
    }

    // ── BUILD METHOD ─────────────────────────────────────────────
    // build() is the FINAL step - terminates the chain
    // validates all fields
    // creates and returns the immutable Request object
    // in REST Assured this is like .when().get() - actually sends request
    public Request build() {
        // validate before building
        validate();

        // build the full URL with query params if any
        if (!queryParams.isEmpty()) {
            StringBuilder fullUrl = new StringBuilder(url);
            fullUrl.append("?");
            queryParams.forEach((key, value) ->
                    fullUrl.append(key).append("=").append(value).append("&"));
            // remove trailing &
            url = fullUrl.substring(0, fullUrl.length() - 1);
        }

        System.out.println("Request built successfully!");
        System.out.println("Method : " + method + " | URL : " + url);

        // create and return immutable Request object
        return new Request(
                url,
                method,
                headers,
                queryParams,
                body,
                timeout,
                followRedirects,
                contentType,
                authToken
        );
    }

    // reset builder to default state - useful for reusing builder
    public RequestBuilder reset() {
        this.url             = "";
        this.method          = "GET";
        this.headers         = new HashMap<>();
        this.queryParams     = new HashMap<>();
        this.body            = "";
        this.timeout         = 30000;
        this.followRedirects = true;
        this.contentType     = "application/json";
        this.authToken       = "";
        System.out.println("Builder reset to defaults.");
        return this;
    }

    // toString - shows current state of builder before building
    @Override
    public String toString() {
        return "RequestBuilder {"
                + "\n  url         : " + url
                + "\n  method      : " + method
                + "\n  contentType : " + contentType
                + "\n  headers     : " + headers
                + "\n  queryParams : " + queryParams
                + "\n  body        : " + body
                + "\n  timeout     : " + timeout + "ms"
                + "\n}";
    }

}
