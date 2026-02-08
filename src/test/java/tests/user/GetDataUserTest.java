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
import java.util.Map;

import static io.restassured.RestAssured.given;

public class GetDataUserTest {

    public String token;

    @BeforeClass
    public void setup() throws Exception {
        // Set base URI dari config.properties
        RestAssured.baseURI = ConfigReader.getProperty("baseUrl");


        // Baca token dari file src/test/resources/json/token.json
        FileReader reader = new FileReader("src/resources/json/token.json");
        JSONObject tokenJson = new JSONObject(new org.json.JSONTokener(reader));
        token = tokenJson.getString("token");
        reader.close();


        System.out.println("Token loaded: " + token);
    }

    @Test
    public void getDataUser() throws IOException {
        String apiKey = ConfigReader.getProperty("xApiKey");

        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("x-api-key", apiKey)
                .when()
                .get("/users")
                .then()
                .extract().response();


        // Print response
        System.out.println("Response: " + response.asString());


        // Validasi status code
        Assert.assertEquals(response.getStatusCode(), 200);

    }

    @Test
    public void GetDataUserById() throws IOException {
        String apiKey = ConfigReader.getProperty("xApiKey");

        String userId = "6";
        System.out.println("User Id: " + userId);

        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("x-api-key", apiKey)
                .when()
                .get("/users/" + userId)
                .then()
                .extract().response();

        // Print response
        System.out.println("Response: " + response.asString());

        // Validasi status code
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void GetDataUserByInvalidId() throws IOException {
    String apiKey = ConfigReader.getProperty("xApiKey");


        int userId = 235235322;
        System.out.println("User Id: " + userId);

        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("x-api-key", ConfigReader.getProperty("xApiKey"))
                .when()
                .get("/users/" + userId)
                .then()
                .extract().response();

        // Print response
        System.out.println("Response: " + response.asString());

        // Validasi status code
        Assert.assertEquals(response.getStatusCode(), 404);
    }
}
