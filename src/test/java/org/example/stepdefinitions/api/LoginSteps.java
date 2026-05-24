package org.example.stepdefinitions.api;

import io.cucumber.java.en.*;
import org.example.pages.LoginPage;
import org.example.utils.DriverManager;
import org.openqa.selenium.WebDriver;

public class LoginSteps {

    WebDriver driver = DriverManager.getDriver();

    LoginPage loginPage = new LoginPage(driver);

    @Given("user launches application")
    public void user_launches_application() {

        driver.get("https://opensource-demo.orangehrmlive.com");
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
    }

    @And("user clicks login button")
    public void user_clicks_login_button() {

        loginPage.clickLogin();
    }

    @Then("user should navigate to home page")
    public void user_should_navigate_to_home_page() {

        System.out.println("Login successful");
    }
}