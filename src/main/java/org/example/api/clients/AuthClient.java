package org.example.api.clients;

import io.restassured.response.Response;
import org.example.api.base.ApiBase;
import org.example.api.models.AuthRequest;

import static io.restassured.RestAssured.given;

public class AuthClient {

    private static final String AUTH_ENDPOINT = "/auth";

    public Response createToken(AuthRequest request) {

        return given()
                .spec(ApiBase.getRequestSpec())
                .body(request)
                .when()
                .post(AUTH_ENDPOINT);
    }

    public Response createToken(String username, String password) {

        return createToken(
                new AuthRequest(username, password));
    }
}