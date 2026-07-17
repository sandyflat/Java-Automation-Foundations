
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question3;

// ForgotPasswordTest - one more child to show the pattern scales
// Adding a new test = just extend BaseTest + implement runTest()
// setup() and teardown() come automatically - no extra work
// This shows how easy it is to add new tests to the framework
public class ForgotPasswordTest extends BaseTest{
    
    private String email;
    private String forgotPasswordUrl;

    public ForgotPasswordTest(String email, String browserName) {
        super("ForgotPasswordTest", browserName);
        this.email = email;
        this.forgotPasswordUrl = "https://myapp.com/forgot-password";
    }

    @Override
    public void runTest() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║    RUNNING FORGOT PASSWORD TEST      ║");
        System.out.println("╚══════════════════════════════════════╝");

        // step 1 - navigate to forgot password page
        navigateTo(forgotPasswordUrl);

        // step 2 - wait for form
        waitForElement("forgotPasswordForm", 10);

        // step 3 - enter email
        typeText("emailField", email);

        // step 4 - click submit
        clickElement("submitButton");

        // step 5 - verify success message
        waitForElement("emailSentMessage", 10);
        String msg = getElementText("emailSentMessage");
        System.out.println("Email sent message : " + msg);

        // step 6 - screenshot
        takeScreenshot("forgot_password_success");

        System.out.println("Forgot password test steps completed!");
    }

}
