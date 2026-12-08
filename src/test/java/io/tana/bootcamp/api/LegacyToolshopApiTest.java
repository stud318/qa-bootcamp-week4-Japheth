package io.tana.bootcamp.api;


import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class LegacyToolshopApiTest {

    static String firstProductId;

    @Test
    void test1() {
        given()
            .when().get("https://api.practicesoftwaretesting.com/products")
            .then().statusCode(200);
    }

    @Test
    void test2() {
        firstProductId = given()
            .when().get("https://api.practicesoftwaretesting.com/products")
            .then().statusCode(200)
            .extract().path("data[0].id");
    }

    @Test
    void test3() {
        given()
            .when().get("https://api.practicesoftwaretesting.com/products/" + firstProductId)
            .then().statusCode(200)
            .body("id", equalTo(firstProductId));
    }

    @Test
    void productCount() {
        given()
            .when().get("https://api.practicesoftwaretesting.com/products")
            .then().statusCode(200)
            .body("total", greaterThan(0));
    }

    @Test
    void brandsWork() {
        given()
            .when().get("https://api.practicesoftwaretesting.com/brands")
            .then().body(notNullValue());
    }

    @Test
    void categories() {
        given()
            .when().get("https://api.practicesoftwaretesting.com/categories")
            .then().statusCode(200)
            .body(notNullValue());
    }

    // @Test
    // void searchWorks() {
    //     given().queryParam("q", "hammer")
    //         .when().get("https://api.practicesoftwaretesting.com/products/search")
    //         .then().statusCode(200);
    // }
}