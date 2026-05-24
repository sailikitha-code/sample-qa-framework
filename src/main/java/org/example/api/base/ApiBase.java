package org.example.api.base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.example.utils.ConfigReader;

public class ApiBase {

    private static RequestSpecification requestSpec;

    private ApiBase() {
    }

    public static RequestSpecification getRequestSpec() {

        if (requestSpec == null) {

            int timeout = Integer.parseInt(
                    ConfigReader.get("api.request.timeout"));

            RestAssured.config = RestAssuredConfig.config()
                    .httpClient(HttpClientConfig.httpClientConfig()
                            .setParam("http.connection.timeout", timeout)
                            .setParam("http.socket.timeout", timeout));

            requestSpec = new RequestSpecBuilder()
                    .setBaseUri(ConfigReader.get("api.base.url"))
                    .setContentType(ContentType.JSON)
                    .setAccept(ContentType.JSON)
                    .addFilter(new RequestLoggingFilter())
                    .addFilter(new ResponseLoggingFilter())
                    .build();
        }

        return requestSpec;
    }

    public static void reset() {
        requestSpec = null;
    }
}