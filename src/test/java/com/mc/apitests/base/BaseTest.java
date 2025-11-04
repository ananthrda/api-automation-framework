package com.mc.apitests.base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import java.util.Properties;

import org.testng.annotations.BeforeClass;

public class BaseTest {

    protected static RequestSpecification requestSpec;

    
    @BeforeClass
public void setup() {
    Properties props = new Properties();

    // priority: system property -> config file -> default
    String base = System.getProperty("api.base");
    if (base == null || base.isBlank()) {
        base = props.getProperty("base.url", "https://api.services.mimecast.com");
    }
    RestAssured.baseURI = base;

    requestSpec = new RequestSpecBuilder()
            .setBaseUri(RestAssured.baseURI)
            .addHeader("Content-Type", "application/json")
            .addHeader("Accept", "application/json")
            .build();

    RestAssured.requestSpecification = requestSpec;
}

}
