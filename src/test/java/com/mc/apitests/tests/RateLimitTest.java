package com.mc.apitests.tests;

import io.restassured.http.ContentType;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import io.restassured.response.Response;

import com.mc.apitests.mock.WireMockServerSetup;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RateLimitTest extends WireMockServerSetup {

    @Test
    public void testRateLimiting_scenario_allows3_then429() {
        // First 3 requests should succeed
        for (int i = 1; i <= 3; i++) {
            given()
                .contentType(ContentType.JSON)
            .when()
                .get("/api/dmarc/reports/rate-limit-test")
            .then()
                .statusCode(200)
                .body("message", equalTo("Request succeeded"));
        }

        // 4th request should hit rate limit
        Response response = given()
            .contentType(ContentType.JSON)
        .when()
            .get("/api/dmarc/reports/rate-limit-test");
     

            int statusCode = response.getStatusCode();
            String body = response.getBody().asPrettyString();
            Reporter.log("Rate limit test response:<br><pre>" + body + "</pre>");
            Reporter.log("status code:<br><pre>" + statusCode + "</pre>");

            Assert.assertEquals(429, statusCode, "Expected 429 but got " + statusCode + " | Body: " + body);
            Assert.assertTrue(body.contains("Rate limit exceeded"), "Body did not contain expected message. Body: " + body);
    }
}
