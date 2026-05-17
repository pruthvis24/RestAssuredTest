package client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.ItemRequest;
import utils.ConfigManager;

public class ItemClient {

    static {
        RestAssured.baseURI = ConfigManager.get("base.url");
    }

    public Response createItem(ItemRequest request) {

        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .header("x-api-key", ConfigManager.get("api.key"))
                .header("Content-Type", ContentType.JSON.toString())
                .body(request)
                .when()
                .post(ConfigManager.get("collectionName") + "/objects")
                .then()
                .extract()
                .response();
    }

    public Response getItem(String id) {

        return RestAssured
                .given()
                .header("x-api-key", ConfigManager.get("api.key"))
                .header("Content-Type", ContentType.JSON.toString())
                .when()
                .get(ConfigManager.get("collectionName") + "/objects/" + id)
                .then()
                .extract()
                .response();
    }

    public Response getItemWithoutAuth(String id) {

        return RestAssured
                .given()
//                .header("x-api-key", ConfigManager.get("api.key"))
                .header("Content-Type", ContentType.JSON.toString())
                .when()
                .get(ConfigManager.get("collectionName") + "/objects/" + id)
                .then()
                .extract()
                .response();
    }

    public Response getAllItemsFromCollection() {

        return RestAssured
                .given()
                .header("x-api-key", ConfigManager.get("api.key"))
                .header("Content-Type", ContentType.JSON.toString())
                .when()
                .get(ConfigManager.get("collectionName") + "/objects")
                .then()
                .extract()
                .response();
    }

    public Response deleteItem(String id) {

        return RestAssured
                .given()
                .header("x-api-key",
                        ConfigManager.get("api.key"))
                .when()
                .delete(ConfigManager.get("collectionName") + "/objects/" + id)
                .then()
                .extract()
                .response();
    }
}
