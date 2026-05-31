package com.assignment;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

public class ApiSteps {

    Response response;

    @Given("user sends GET request")
    public void getRequest() {
        response = given().when()
                .get("https://echo.free.beeceptor.com/sample-request?author=beeceptor");
    }

    @Then("validate path ip and headers")
    public void validateGet() {
        response.then().statusCode(200);
        response.then().body("path", notNullValue());
        response.then().body("ip", notNullValue());
        response.then().body("headers", notNullValue());
    }

    @Given("user sends POST request with order payload")
    public void postRequest() {
        String payload = "{ \"order_id\":\"12345\", \"customer\":{\"name\":\"Jane Smith\",\"email\":\"janesmith@example.com\"},\"items\":[{\"product_id\":\"A101\",\"name\":\"Wireless Headphones\"}],\"payment\":{\"method\":\"credit_card\",\"amount\":111.97}}";

        response = given()
                .contentType("application/json")
                .body(payload)
                .when()
                .post("http://echo.free.beeceptor.com/sample-request?author=beeceptor");

        System.out.println("POST Response:");
        response.prettyPrint();
    }

    @Then("validate customer payment and product information")
    public void validatePost() {

        response.then()
                .statusCode(anyOf(is(200), is(201)))
                .body("parsedBody.customer.name", equalTo("Jane Smith"))
                .body("parsedBody.customer.email", equalTo("janesmith@example.com"))
                .body("parsedBody.items[0].product_id", equalTo("A101"))
                .body("parsedBody.items[0].name", equalTo("Wireless Headphones"))
                .body("parsedBody.payment.method", equalTo("credit_card"));
    }
}
