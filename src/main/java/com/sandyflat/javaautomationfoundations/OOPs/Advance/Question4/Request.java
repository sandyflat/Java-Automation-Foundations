
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question4;

// Request is the FINAL PRODUCT of the builder

import java.util.Map;

// RequestBuilder builds this object step by step
// Once built - Request object is immutable (cannot be changed)
// This is important - built request should not change mid-flight
public class Request {
    
    // all fields are final - cannot be changed after object is built
    // this is immutability - once built, stays the same
    private final String url;
    private final String method;
    private final Map<String, String> headers;
    private final Map<String, String> queryParams;
    private final String body;
    private final int timeout;
    private final boolean followRedirects;
    private final String contentType;
    private final String authToken;

    // constructor is package-private (no modifier)
    // only RequestBuilder inside same package can create Request
    // outside classes cannot directly create Request object
    // they MUST use RequestBuilder - this enforces the builder pattern
    Request(String url,
            String method,
            Map<String, String> headers,
            Map<String, String> queryParams,
            String body,
            int timeout,
            boolean followRedirects,
            String contentType,
            String authToken) {
        this.url             = url;
        this.method          = method;
        this.headers         = headers;
        this.queryParams     = queryParams;
        this.body            = body;
        this.timeout         = timeout;
        this.followRedirects = followRedirects;
        this.contentType     = contentType;
        this.authToken       = authToken;
    }

    // getters - read only, no setters
    public String getUrl() { return url; }
    public String getMethod() { return method; }
    public Map<String, String> getHeaders() { return headers; }
    public Map<String, String> getQueryParams() { return queryParams; }
    public String getBody() { return body; }
    public int getTimeout() { return timeout; }
    public boolean isFollowRedirects() { return followRedirects; }
    public String getContentType() { return contentType; }
    public String getAuthToken() { return authToken; }

    // print all request details - useful for debugging
    // in real REST Assured this is like .log().all()
    public void printRequest() {
        System.out.println("======= HTTP Request Details =======");
        System.out.println("URL            : " + url);
        System.out.println("Method         : " + method);
        System.out.println("Content Type   : " + contentType);
        System.out.println("Timeout        : " + timeout + "ms");
        System.out.println("Follow Redirect: " + followRedirects);

        if (authToken != null && !authToken.isEmpty()) {
            System.out.println("Auth Token     : Bearer "
                    + authToken.substring(0, Math.min(10, authToken.length()))
                    + "...");
        }

        if (!headers.isEmpty()) {
            System.out.println("Headers        :");
            headers.forEach((key, value) ->
                    System.out.println("  " + key + " : " + value));
        }

        if (!queryParams.isEmpty()) {
            System.out.println("Query Params   :");
            queryParams.forEach((key, value) ->
                    System.out.println("  " + key + " = " + value));
        }

        if (body != null && !body.isEmpty()) {
            System.out.println("Request Body   : " + body);
        }

        System.out.println("====================================");
    }

}
