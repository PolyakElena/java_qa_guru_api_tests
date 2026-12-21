package tests;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

public class TestBase {

    protected static RequestSpecification authSpec;

    @BeforeAll
    public static void setUp() {
        RestAssured.baseURI = "https://selenoid.autotests.cloud";


        authSpec = new RequestSpecBuilder()
                .setAuth(RestAssured.basic("user1", "1234"))
                .build();
    }
}