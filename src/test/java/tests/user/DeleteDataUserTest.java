package tests.user;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ConfigReader;

import java.io.FileReader;
import java.io.IOException;

import static io.restassured.RestAssured.given;

public class DeleteDataUserTest {

    private String token;

    @BeforeClass
    public void setup() throws Exception {
        // Set base URI dari config.properties
        RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

        // Baca token dari file src/test/resources/json/token.json
        FileReader reader = new FileReader("src/resources/json/token.json");
        JSONObject tokenJson = new JSONObject(new JSONTokener(reader));
        token = tokenJson.getString("token");
        reader.close();

        System.out.println("Token loaded: " + token);
    }

    @Test
    public void deleteDataUser() throws IOException {
        String apiKey = ConfigReader.getProperty("xApiKey");
        String userId = "ae169923-9fb5-41ab-9368-143cf438a004";

        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .when()
                .delete("/app-users/" + userId)
                .then()
                .extract().response();

        // Print response
        System.out.println("Response: " + response.asString());

        // Validasi status code
    Assert.assertEquals(response.getStatusCode(), 200);

    }

    @Test
    public void deleteDataUserNotFound() throws IOException {
        String apiKey = ConfigReader.getProperty("xApiKey");
        String userId = "e9393ddd-c5be-41f3-bd25-7adac39aaebe";

        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .when()
                .delete("/app-users/" + userId)
                .then()
                .extract().response();

        // Print response
        System.out.println("Response: " + response.asString());

        // Validasi status code
        Assert.assertEquals(response.getStatusCode(), 404);
        // 2. Validasi isi pesan error di response body
        String errorMessage = response.jsonPath().getString("error");
        Assert.assertEquals(errorMessage, "App user not found");

    }
}
