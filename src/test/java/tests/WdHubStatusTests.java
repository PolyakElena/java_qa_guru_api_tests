package tests;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.core.IsEqual.equalTo;

public class WdHubStatusTests extends TestBase {
    String HEADER_AUTHENTICATE = "Basic realm=\"Selenoid\"";
    String HEADER_AUTHORIZATION_REQUIRED = "Authorization Required";

    @Test
    public void statusTest() {
        given().
                auth().preemptive().basic("user1", "1234")
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200);

//        given()
//                .log().all()
//                .auth().basic("user1", "1234")
//                .when()
////                .get("https://user1:1234@selenoid.autotests.cloud/wd/hub/status") BAD PRACTICE
//                .get("https://selenoid.autotests.cloud/wd/hub/status")
//                .then()
//                .log().all()
//                .statusCode(200);

    }

    @Test
    public void unauthorizedStatusTest() {
        given()
                .log().all()
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(401)
                .header("WWW-Authenticate", HEADER_AUTHENTICATE)
                .body(containsString(HEADER_AUTHORIZATION_REQUIRED));
    }

    @Test
    public void MmessageTextTest() {
        given().
                auth().preemptive().basic("user1", "1234")
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200)
                .body("value.message", startsWith("Selenoid v3.0.19 built at "));
    }

    @Test
    public void readyTextTest() {
        given().
                auth().preemptive().basic("user1", "1234")
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200)
                .body("value.ready", equalTo(true));
    }


    @Test
    public void wdSchemaTest() {
        given().
                auth().preemptive().basic("user1", "1234")
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/wd_response_schema.json"));
    }

    @Test
    public void emptyLoginTest() {
        given().
                auth().preemptive().basic("", "1234")
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(401)
                .header("WWW-Authenticate", HEADER_AUTHENTICATE)
                .body(containsString(HEADER_AUTHORIZATION_REQUIRED));
    }

    @Test
    public void invalidPasswordTest() {
        given().
                auth().preemptive().basic("user1", "user1")
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(401)
                .header("WWW-Authenticate", HEADER_AUTHENTICATE)
                .body(containsString(HEADER_AUTHORIZATION_REQUIRED));
    }

    @Test
    public void emptyPasswordTest() {
        given().
                auth().preemptive().basic("user1", "")
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(401)
                .header("WWW-Authenticate", HEADER_AUTHENTICATE)
                .body(containsString(HEADER_AUTHORIZATION_REQUIRED));
    }

}