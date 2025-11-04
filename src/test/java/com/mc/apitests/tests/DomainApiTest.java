package com.mc.apitests.tests;

import com.mc.apitests.mock.WireMockServerSetup;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;

public class DomainApiTest extends WireMockServerSetup {

        @Test
        public void getDomains_returns200_and_domainList() {
            given()
            .when()
                .get("/api/dmarc/domains")
            .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("data", hasSize(greaterThanOrEqualTo(1)))
                .body("data[0].domain", equalTo("example.com"));
        }
}
