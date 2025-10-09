package core;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matcher;
import org.testng.annotations.BeforeClass;

import java.util.Map;

import static core.AllureListener.withAllure;
import static core.TestData.*;
import static io.restassured.RestAssured.given;

public class BaseApiTest {

    protected RequestSpecification requestSpec;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = BASE_URI;
        requestSpec = given()
                .filter(withAllure())
                .header("x-api-key", API_KEY)
                .contentType("application/json");
    }

    @Step("Perform GET request to endpoint: {endpoint}")
    protected Response get(String endpoint) {
        return requestSpec
                .when()
                .get(endpoint);
    }

    @Step("Perform POST request to endpoint: {endpoint} with body")
    protected Response post(String endpoint, String body) {
        return requestSpec
                .body(body)
                .when()
                .post(endpoint);
    }

    @Step("Validate GET response for endpoint: {endpoint} with body matchers")
    protected void performGetAndValidate(String endpoint, Map<String, Matcher<?>> bodyMatchers) {
        get(endpoint)
                .then()
                .statusCode(STATUS_OK);

        bodyMatchers.forEach((path, matcher) -> {
            get(endpoint).then().body(path, matcher);
        });
    }

    @Step("Validate POST response for endpoint: {endpoint} with body matchers")
    protected void performPostAndValidate(String endpoint, String requestBody, Map<String, Matcher<?>> responseMatchers) {
        post(endpoint, requestBody)
                .then()
                .statusCode(STATUS_CREATED);

        responseMatchers.forEach((path, matcher) -> post(endpoint, requestBody).then().body(path, matcher));
    }
}