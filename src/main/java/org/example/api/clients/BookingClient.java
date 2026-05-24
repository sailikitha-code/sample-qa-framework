package org.example.api.clients;

import io.restassured.response.Response;
import org.example.api.base.ApiBase;
import org.example.api.models.Booking;

import static io.restassured.RestAssured.given;

public class BookingClient {

    private static final String BOOKING_ENDPOINT = "/booking";

    public Response getAllBookings() {

        return given()
                .spec(ApiBase.getRequestSpec())
                .when()
                .get(BOOKING_ENDPOINT);
    }

    public Response getBookingById(int id) {

        return given()
                .spec(ApiBase.getRequestSpec())
                .pathParam("id", id)
                .when()
                .get(BOOKING_ENDPOINT + "/{id}");
    }

    public Response createBooking(Booking booking) {

        return given()
                .spec(ApiBase.getRequestSpec())
                .body(booking)
                .when()
                .post(BOOKING_ENDPOINT);
    }

    public Response updateBooking(int id,
                                  Booking booking,
                                  String token) {

        return given()
                .spec(ApiBase.getRequestSpec())
                .header("Cookie", "token=" + token)
                .pathParam("id", id)
                .body(booking)
                .when()
                .put(BOOKING_ENDPOINT + "/{id}");
    }

    public Response partialUpdateBooking(int id,
                                         String jsonBody,
                                         String token) {

        return given()
                .spec(ApiBase.getRequestSpec())
                .header("Cookie", "token=" + token)
                .pathParam("id", id)
                .body(jsonBody)
                .when()
                .patch(BOOKING_ENDPOINT + "/{id}");
    }

    public Response deleteBooking(int id,
                                  String token) {

        return given()
                .spec(ApiBase.getRequestSpec())
                .header("Cookie", "token=" + token)
                .pathParam("id", id)
                .when()
                .delete(BOOKING_ENDPOINT + "/{id}");
    }
}