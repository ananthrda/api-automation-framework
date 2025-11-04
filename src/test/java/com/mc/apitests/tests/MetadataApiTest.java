package com.mc.apitests.tests;

import com.mc.apitests.mock.WireMockServerSetup;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class MetadataApiTest extends WireMockServerSetup {

    @Test
    public void getMetadata_nonExistentId_returns404() {
        given()
            .accept(ContentType.JSON)
        .when()
            .get("/api/dmarc/metadata/9999")
        .then()
            .statusCode(404)
            .contentType(ContentType.JSON)
            .body("error", equalTo("Metadata not found"))
            .body("code", equalTo(404));
    }
}
