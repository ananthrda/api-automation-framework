package com.mc.apitests.mock;

import com.github.tomakehurst.wiremock.WireMockServer;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;

public class WireMockServerSetup {
    protected static WireMockServer wireMockServer;

    @BeforeClass
    public void startWireMock() {
        wireMockServer = new WireMockServer(wireMockConfig().port(8080)
            .usingFilesUnderClasspath("wiremock"));
        wireMockServer.start();
    }

    @AfterClass
    public void stopWireMock() {
        if (wireMockServer != null) wireMockServer.stop();
    }
}
