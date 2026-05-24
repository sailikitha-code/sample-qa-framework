package org.example.stepdefinitions.api;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.example.api.clients.AuthClient;
import org.example.api.context.ScenarioContext;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class AuthSteps {

    private final AuthClient authClient =
            new AuthClient();

    private final ScenarioContext context =
            new ScenarioContext();

    @Given("user generates auth token")
    public void user_generates_auth_token() {

        Response response =
                authClient.createToken(
                        "admin",
                        "password123");

        context.setLastResponse(response);

        String token =
                response.jsonPath()
                        .getString("token");

        context.setAuthToken(token);
    }

    @Then("token should be generated")
    public void token_should_be_generated() {

        assertEquals(
                context.getLastResponse().statusCode(),
                200);

        assertNotNull(
                context.getAuthToken());
    }
}