package assertions;

import io.restassured.response.Response;

import static org.hamcrest.Matchers.*;

public class ItemAssertions {

    public static void verifyItemCreated(Response response, String itemName) {

        response.then()
                .statusCode(200)
                .body("name", equalTo(itemName))
                .body("id", notNullValue())
                .body("data.cpuModel", notNullValue());
    }
}
