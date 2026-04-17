package stepdefinition;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class stepdefinition {

    Response res;

    @Given("BaseUri is set")
    public void setBaseUri() {
        RestAssured.baseURI = "https://api.spoonacular.com";
    }

    @When("I send GET request to retrieve data")
    public void get() {
        res = given()
                .queryParam("apiKey", "d9f11da11fec4f5983b0c34692310cc5")
                .queryParam("minCarbs", 2)
                .queryParam("maxFat", 45)
        .when()
                .get("/recipes/findByNutrients");
    }

    @Then("I validate the response statusCode")
    public void validateStatusCode() {
        res.then().statusCode(200);
    }
    
    @When("I send GET request to retrieve invalid data")
    public void getinvalid() {
        res = given()
                .queryParam("apiKey", "d9f11da11fec4f5983b0c34692310cc5")
                .queryParam("minCarbs", 2)
                .queryParam("maxFat", "abc")
        .when()
                .get("/recipes/findByNutrients");
    }

    @Then("To validate the response statusCode")
    public void tovalidateStatusCode() {
        res.then().statusCode(400);
    }
}