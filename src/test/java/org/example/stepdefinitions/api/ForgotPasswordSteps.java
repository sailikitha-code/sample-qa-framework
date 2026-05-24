package org.example.stepdefinitions.api;

import io.cucumber.java.en.*;
import org.example.pages.ForgotPasswordPage;
import org.example.utils.DriverManager;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordSteps {

    WebDriver driver = DriverManager.getDriver();

    ForgotPasswordPage forgotPasswordPage =
            new ForgotPasswordPage(driver);

    @Given("user opens forgot password page")
    public void user_opens_forgot_password_page() {

        DriverManager.getDriver().get("https://example.com/forgot-password");
    }

    @When("user enters registered email")
    public void user_enters_registered_email() {

        forgotPasswordPage.enterEmail("test@example.com");
    }

    @When("user clicks reset password button")
    public void user_clicks_reset_password_button() {

        forgotPasswordPage.clickResetButton();
    }

    @Then("password reset link should be sent")
    public void password_reset_link_should_be_sent() {

        System.out.println("Reset link sent");
    }
}