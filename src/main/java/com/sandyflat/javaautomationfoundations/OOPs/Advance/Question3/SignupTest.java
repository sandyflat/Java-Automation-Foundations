
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question3;

// SignupTest extends BaseTest
// Gets setup() teardown() and all utility methods FREE
// Only implements its OWN runTest() with signup specific steps
//
// Notice - SignupTest.runTest() is completely different from
// LoginTest.runTest() - different pages, different fields
// But setup() and teardown() are exactly the same - inherited
public class SignupTest extends BaseTest{
    
    // SignupTest specific fields
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String confirmPassword;
    private String signupUrl;

    // constructor
    public SignupTest(String firstName,
                      String lastName,
                      String email,
                      String password,
                      String browserName) {
        super("SignupTest", browserName);
        this.firstName       = firstName;
        this.lastName        = lastName;
        this.email           = email;
        this.password        = password;
        this.confirmPassword = password; // same as password
        this.signupUrl       = "https://myapp.com/signup";
    }

    // implementing the ABSTRACT method from BaseTest
    // SignupTest's OWN specific test steps
    // completely different from LoginTest's runTest()
    @Override
    public void runTest() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        RUNNING SIGNUP TEST           ║");
        System.out.println("╚══════════════════════════════════════╝");

        // step 1 - navigate to signup page
        navigateTo(signupUrl);

        // step 2 - wait for signup form
        waitForElement("signupForm", 10);

        // step 3 - enter first name
        typeText("firstNameField", firstName);

        // step 4 - enter last name
        typeText("lastNameField", lastName);

        // step 5 - enter email
        typeText("emailField", email);

        // step 6 - enter password
        typeText("passwordField", password);

        // step 7 - confirm password
        typeText("confirmPasswordField", confirmPassword);

        // step 8 - accept terms and conditions checkbox
        clickElement("termsCheckbox");

        // step 9 - click signup button
        clickElement("signupButton");

        // step 10 - wait for success message
        waitForElement("successMessage", 15);

        // step 11 - verify success message
        String successMsg = getElementText("successMessage");
        System.out.println("Signup success message : " + successMsg);

        // step 12 - verify email confirmation message shown
        String emailMsg = getElementText("emailConfirmationMsg");
        System.out.println("Email confirmation : " + emailMsg);

        // step 13 - take screenshot of successful signup
        takeScreenshot("signup_success");

        System.out.println("Signup test steps completed!");
    }

}
