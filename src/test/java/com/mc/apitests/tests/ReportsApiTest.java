package com.mc.apitests.tests;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import com.mc.apitests.mock.WireMockServerSetup;

public class ReportsApiTest extends WireMockServerSetup{


        @Test
        public void getReports_pagination_returnsfirsttwoitems(){
            given().queryParam("page",1).queryParam("limit",2)
            .when().get("/api/dmarc/reports")
            .then().statusCode(200).contentType(ContentType.JSON).body("page",equalTo(1))
            .body("limit",equalTo(2)).body("reports",hasSize(2))
            .body("reports[0].domain",equalTo("example1.com"));

        }
        @Test
public void postReports_withoutAuthToken_returns401() {
    Response response = given()
        .contentType(ContentType.JSON)
        .body("{\"domain\":\"example.com\",\"dmarcPass\":95,\"totalEmails\":500}")
    .when()
        .post("/api/dmarc/reports/unauthorized-test");
    
        int statuscode = response.getStatusCode();
        String responseBody = response.getBody().asPrettyString();

        Reporter.log("Response code is  " + statuscode + "and response body is:<br><pre>" + responseBody + "</pre>"); 
        Assert.assertEquals(401, statuscode, "Expected 401 but got " + statuscode + " | Body: " + responseBody);
}

@Test
public void postReports_withInvalidToken_returns403() {
    given()
        .contentType(ContentType.JSON)
        .header("Authorization", "Bearer invalid_token_123")
        .body("{\"domain\":\"example.com\",\"dmarcPass\":95,\"totalEmails\":500}")
    .when()
        .post("/api/dmarc/reports")
    .then()
        .statusCode(403)
        .body("error", equalTo("Forbidden"));
}

        

    @Test
    public void getReports_pagination_returnsremainingItems(){
        given().queryParam("page",2)
        .queryParam("limit",2)
        .when()
        .get("/api/dmarc/reports")
        .then()
        .statusCode(200)
        .contentType(ContentType.JSON)
        .body("page",equalTo(2))
        .body("reports",hasSize(2))
        .body("reports[0].domain",equalTo("example3.com"));


    }

    @Test
    public void getreports_pagination_validPage_returnsExpectedSubset(){

    given()
    .when().get("/api/dmarc/reports?page=1&limit=2")
    .then().statusCode(200)
    .body("page",equalTo(1))
    .body("limit",equalTo(2))
    .body("reports",hasSize(2));



    }

    @Test
    public void getReports_invalidPage_retrunsBadRequest(){
        given().queryParam("page",-1)
        .when().get("/api/dmarc/reports")
        .then().statusCode(400).contentType(ContentType.JSON)
        .body("error",equalTo("Invalid page number"));

    }
    @Test
public void getReports_withoutQueryParams_returnsDefaultPage() {
    given()
    .when().get("/api/dmarc/reports")
    .then()
    .statusCode(404)
    .body("error", equalTo("Missing required query parameters"));
   
    
}
@Test
public void postReports_malformedJson_returns400() {
    given()
        .body("invalid-json")
        .header("Content-Type", "application/json")
    .when()
        .post("/api/dmarc/reports")
    .then()
        .statusCode(400)
        .body("error", equalTo("Malformed JSON"));
}

@Test
public void postReports_missingRequiredField_returns400() {
    given()
        .body("{\"dmarcPass\":95,\"totalEmails\":500}")
        .header("Content-Type", "application/json")
    .when()
        .post("/api/dmarc/reports")
    .then()
        .statusCode(400)
        .body("error", equalTo("Missing required field: domain"));
}

@Test
public void postReports_validRequest_retruns201(){
    given()
    .body("{\"domain\":\"example.com\",\"dmarcPass\":95,\"totalEmails\":500}")
    .header("Content-Type","application/json")
    .when()
    .post("/api/dmarc/reports")
    .then()
    .statusCode(201)
    .body("message",equalTo("Report ingested successfully"));
}


@Test
public void deleteReport_existingId_returns204() {
    // create
    Integer id = given()
        .contentType(ContentType.JSON)
        .body("{\"domain\":\"example.com\",\"dmarcPass\":95,\"totalEmails\":500}")
    .when()
        .post("/api/dmarc/reports")
    .then()
        .statusCode(201)
        .body("id", notNullValue())
        .extract()
        .path("id");

    // delete
    given().when()
        .delete("/api/dmarc/reports/" + id)
    .then()
        .statusCode(204);
}


@Test
public void postReports_sameIdempotencyKey_returnsSameId(){
 String key = "idem-key-1";
 String payload = "{\"domain\":\"example.com\",\"dmarcPass\":95,\"totalEmails\":500}";
 Integer id1 = given()
 .header("Content-Type","application/json")
 .header("Idempotency-Key",key)
 .body(payload)
 .when()
 .post("api/dmarc/reports")
 .then()
 .statusCode(201)
.extract()
.path("id");

Integer id2  = given()
.header("Content-Type","application/json")
.header("Idempotency-Key",key)  
.body(payload)
.when()
.post("/api/dmarc/reports")
.then()
.statusCode(201)
.extract()
.path("id");
assert id1.equals(id2);
}

    }

    