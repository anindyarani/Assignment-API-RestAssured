package tests.user;


import body.user.CreateUserBody;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.Utils;

import java.io.FileReader;
import java.io.IOException;

import static io.restassured.RestAssured.given;

public class AddDataUserTest {

    private String token;

    @BeforeClass
    public void setup() throws Exception {
        // Set base URI
        RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

        // Baca token dari file token.json
        FileReader reader = new FileReader("src/resources/json/token.json");
        JSONObject tokenJson = new JSONObject(new org.json.JSONTokener(reader));
        token = tokenJson.getString("token");
        reader.close();
    }

    @Test
    public void createSportActivity() throws IOException {
        String apiKey = ConfigReader.getProperty("xApiKey");

        String invalidEmail = "hendra@mail";
        // Buat body dari class
        CreateUserBody bodyObj = new CreateUserBody();
        JSONObject requestBody = bodyObj.getCreateUserBody(Utils.generateRandomId(), invalidEmail);

        // Kirim request POST
        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(requestBody.toString())
                .when()
                .post("/users")
                .then()
                .extract().response();

        System.out.println("Response: " + response.asString());

        // Validasi status code
        Assert.assertEquals(response.getStatusCode(), 201);
        // Di dalam method @Test kamu:

        // Memastikan field spesifik di dalam objek pertama
        String id = response.jsonPath().getString("id");
        String email = response.jsonPath().getString("email");

        Assert.assertNotNull(id, "ID should not be null");
        Assert.assertNotNull(email, "Email should not be null");
    }


    @Test
    public void emailUserWithoutAt() throws IOException {
        String apiKey = ConfigReader.getProperty("xApiKey");

        String invalidEmail = "hendra_tanpa_domain";
        // Buat body dari class
        CreateUserBody bodyObj = new CreateUserBody();
        JSONObject requestBody = bodyObj.getCreateUserBody(Utils.generateRandomId(), invalidEmail);

        // Kirim request POST
        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(requestBody.toString())
                .when()
                .post("/users")
                .then()
                .extract().response();

        System.out.println("Response: " + response.asString());

        // Validasi status code
        Assert.assertEquals(response.getStatusCode(), 201);

    }
}