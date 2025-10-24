package com.api.testing.tests;
import com.api.testing.base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserTests extends BaseTest{
        String username = "testuser123";

        @Test(priority = 1)
        public void createUser() {
            String requestBody = """
                {
                    "id": 1,
                    "username": "testuser123",
                    "firstName": "Nimesha",
                    "lastName": "Ayeepireddy",
                    "email": "nimesha@example.com",
                    "password": "password123",
                    "phone": "1234567890",
                    "userStatus": 1
                }
                """;

            var response = RestAssured.given()
                    .contentType(ContentType.JSON)
                    .body(requestBody)
                    .when()
                    .post("/user")
                    .then()
                    .statusCode(200)
                    .extract()
                    .response();

            Assert.assertTrue(response.asString().contains("message"), "User creation failed!");
        }

        @Test(priority = 2)
        public void getUser() throws InterruptedException {
            Thread.sleep(3000);
            var response = RestAssured.given()
                    .when()
                    .get("/user/" + username)
                    .then()
                    .log().all()
                    .statusCode(200)
                    .extract()
                    .response();

            String user = response.jsonPath().getString("username");
            Assert.assertEquals(user, username, "Username not matched!");
        }

        @Test(priority = 3)
        public void updateUser() {
            String requestBody = """
                {
                    "id": 1,
                    "username": "testuser123",
                    "firstName": "NimeshaUpdated",
                    "lastName": "Ayeepireddy",
                    "email": "nimesha_updated@example.com",
                    "password": "password123",
                    "phone": "9999999999",
                    "userStatus": 1
                }
                """;

            RestAssured.given()
                    .contentType(ContentType.JSON)
                    .body(requestBody)
                    .when()
                    .put("/user/" + username)
                    .then()
                    .statusCode(200);

            System.out.println("User updated successfully ");
        }

        @Test(priority = 4)
        public void deleteUser() {
            RestAssured.given()
                    .when()
                    .delete("/user/" + username)
                    .then()
                    .statusCode(200);

            System.out.println("User deleted successfully");
        }
    }


