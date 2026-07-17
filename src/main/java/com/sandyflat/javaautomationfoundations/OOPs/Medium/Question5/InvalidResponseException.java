
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question5;

// Custom Exception class
// extends RuntimeException means this is an UNCHECKED exception
// caller does NOT need to use try-catch compulsorily
// but SHOULD use it for good practice
// In real REST Assured frameworks custom exceptions extend RuntimeException
public class InvalidResponseException extends RuntimeException{
    
    // field to store the status code that caused the exception
    private int statusCode;

    // field to store the response body at time of failure
    private String responseBody;

    // Constructor 1 - simple message only
    public InvalidResponseException(String message) {
        super(message); // passes message to RuntimeException parent
    }

    // Constructor 2 - message with status code and body
    // this is more useful - tells exactly what went wrong
    public InvalidResponseException(String message,
                                    int statusCode,
                                    String responseBody) {
        super(message); // passes message to RuntimeException parent
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    // Constructor 3 - message with cause (original exception)
    // useful when wrapping another exception
    public InvalidResponseException(String message, Throwable cause) {
        super(message, cause);
    }

    // getters - to access exception details in catch block
    public int getStatusCode() {
        return statusCode;
    }

    public String getResponseBody() {
        return responseBody;
    }

    // override toString for better error message printing
    @Override
    public String toString() {
        return "InvalidResponseException {"
                + "\n  message     : " + getMessage()
                + "\n  statusCode  : " + statusCode
                + "\n  responseBody: " + responseBody
                + "\n}";
    }

}
