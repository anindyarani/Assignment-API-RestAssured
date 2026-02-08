package tests.user;

import body.user.UpdateUserBody;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ConfigReader;

import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;

public class UpdateDataUserTest {
    @Test
    public void updateDataUser() throws Exception {
        // Set Base URI dari ConfigReader
        RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

        // Ambil token dari file token.json
        String tokenFile = "src/resources/json/token.json";
        String tokenContent = new String(Files.readAllBytes(Paths.get(tokenFile)));
        JSONObject tokenJson = new JSONObject(tokenContent);
        String token = tokenJson.getString("token");


        // Baca body dari file JSON
        UpdateUserBody bodyHelper = new UpdateUserBody();
        JSONObject requestBody = bodyHelper.getBodyFromFile("src/resources/json/updateUser.json");

        // Di sini kamu merubah isi JSON sesuai keinginanmu
        String newEmail = "email-baru@example.com";

        requestBody.put("email", newEmail); // Merubah value "email" di JSON
        String apiKey = ConfigReader.getProperty("xApiKey");
        String userId = "4";
        // Kirim request PUT
        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(requestBody.toString())
                .when()
                .put("/users/" + userId)
                .then()
                .extract().response();

        // Print response
        System.out.println("Response: " + response.asString());
        System.out.println("User Id: " + userId);

        // Validasi
        Assert.assertEquals(response.getStatusCode(), 200);
    }


    @Test
    public void updateDataUser_DuplicateId_ShouldFail() throws Exception {
        // Set Base URI dari ConfigReader
        RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

        // Ambil token dari file token.json
        String tokenFile = "src/resources/json/token.json";
        String tokenContent = new String(Files.readAllBytes(Paths.get(tokenFile)));
        JSONObject tokenJson = new JSONObject(tokenContent);
        String token = tokenJson.getString("token");

        // Baca body dari file JSON
        UpdateUserBody bodyHelper = new UpdateUserBody();
        JSONObject requestBody = bodyHelper.getBodyFromFile("src/resources/json/updateUser.json");

        // DATA YANG INGIN DIUBAH
        String inputId = "ID-YANG-SUDAH-ADA-DI-DATABASE"; // ID duplikat untuk memicu error

        requestBody.put("id", inputId); // Menginput ID yang sudah ada ke dalam body

        String apiKey = ConfigReader.getProperty("xApiKey");
        String userId = "e9393ddd-c5be-41f3-bd25-7adac39aaebe"; // ID user yang sedang diedit

        // Kirim request PUT
        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(requestBody.toString())
                .when()
                .put("/app-users/" + userId)
                .then()
                .extract().response();

        // Print response untuk debugging
        System.out.println("Response: " + response.asString());


        // 1. Validasi Status Code
        // Jika server benar, dia akan mengembalikan 400/409.
        // Jika kamu paksa Assert ke 200, maka test akan FAILED jika server mengirim error.
        Assert.assertEquals(response.getStatusCode(), 200, "Test failed karena status code bukan 200");

        /// Ambil ID dari dalam objek 'data'
        String actualId = response.jsonPath().getString("data.id");

        // Print untuk memastikan datanya terambil sebelum asersi
        System.out.println("ID yang didapat dari response: " + actualId);

        // Lakukan asersi
        Assert.assertNotEquals(actualId, inputId, "Test Failed: ID ternyata berhasil diubah padahal seharusnya tidak boleh!");
    }
}
