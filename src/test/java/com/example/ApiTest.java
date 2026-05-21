package com.example;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class ApiTest {

    @Test
    public void getUser_ShouldReturn200AndDataIdEqual2() {
        Response response =
                given()
                        .baseUri("https://reqres.in")
                        .basePath("/api/users/2")
                .when()
                        .get()
                .then()
                        .extract()
                        .response();

        // Given-When-Then validations
        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.jsonPath().getInt("data.id"), equalTo(2));
        assertThat(response.jsonPath().getString("data.email"), notNullValue());
        assertThat(response.jsonPath().getString("data.first_name"), notNullValue());
    }
}
