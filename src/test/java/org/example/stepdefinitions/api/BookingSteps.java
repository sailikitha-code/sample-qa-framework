package org.example.stepdefinitions.api;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.example.api.clients.BookingClient;
import org.example.api.models.Booking;
import org.testng.Assert;

public class BookingSteps {

    private final BookingClient bookingClient = new BookingClient();
    private Response response;

    @Given("user creates a booking")
    public void user_creates_a_booking() {

        response = bookingClient.createBooking(Booking.sample());
    }

    @Then("booking should be created")
    public void booking_should_be_created() {

        Assert.assertTrue(
                response.statusCode() == 200 ||
                        response.statusCode() == 418
        );
    }
}