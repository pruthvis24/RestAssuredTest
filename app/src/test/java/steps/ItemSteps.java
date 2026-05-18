package steps;

import assertions.ItemAssertions;
import client.ItemClient;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.ItemData;
import models.ItemRequest;
import utils.TestContext;

import static org.hamcrest.Matchers.*;

public class ItemSteps {

    private final ItemClient client = new ItemClient();

    @Given("a {string} item is prepared")
    public void prepareItem(String itemName) {

        TestContext.itemRequest = ItemRequest.builder()
                .name(itemName)
                .data(new ItemData())
                .build();
    }

    @And("the CPU model is {string}")
    public void setCpuModel(String cpuModel) {

        TestContext.itemRequest.getData()
                .setCpuModel(cpuModel);
    }

    @And("has a price of {string}")
    public void setPrice(String price) {

        TestContext.itemRequest.getData()
                .setPrice(price);
    }

    @When("the request to add the item is made")
    public void createItem() {

        TestContext.response =
                client.createItem(TestContext.itemRequest);

        TestContext.itemId =
                TestContext.response.jsonPath().getString("id");
    }

    @Then("a {int} response code is returned")
    public void verifyStatusCode(int statusCode) {

        TestContext.response.then()
                .statusCode(statusCode);
    }

    @Then("a {string} is created")
    public void verifyItemCreated(String itemName) {

        ItemAssertions.verifyItemCreated(
                TestContext.response,
                itemName
        );
    }

    @Given("create an item")
    public void createAnItem() {

        TestContext.itemRequest = ItemRequest.builder()
                .name("Test Device")
                .data(
                        ItemData.builder()
                                .cpuModel("M3")
                                .price("999")
                                .hardDiskSize("512 GB")
                                .build()
                )
                .build();

        TestContext.response =
                client.createItem(TestContext.itemRequest);

        TestContext.itemId =
                TestContext.response.jsonPath()
                        .getString("id");
    }

    @When("the request to retrieve the item is made")
    public void retrieveItem() {

        TestContext.response =
                client.getItem(TestContext.itemId);
        TestContext.response.prettyPrint();
    }

    @When("the request to retrieve the item is made without authentication")
    public void retrieveItemWithoutAuthentication() {

        TestContext.response =
                client.getItemWithoutAuth(TestContext.itemId);
    }

    @Then("the item details are returned")
    public void verifyItemDetails() {

        TestContext.response.then()
                .statusCode(200)
                .body("id",
                        equalTo(TestContext.itemId))
                .body("name",
                        equalTo("Test Device"))
                .body("data.cpuModel",
                        equalTo("M3"))
                .body("data.price",
                        equalTo("999"))
                .body("data.hardDiskSize",
                        equalTo("512 GB"));
    }

    @When("the request to list all items is made")
    public void listItems() {

        TestContext.response =
                client.getAllItemsFromCollection();
        TestContext.response.prettyPrint();
    }

    @Then("multiple items are returned")
    public void verifyMultipleItemsReturned() {

        TestContext.response.then()
                .statusCode(200)
                .body("size()", greaterThan(1))
                .body("[0].id", notNullValue())
                .body("[0].name", notNullValue());
    }

    @When("the request to delete the item is made")
    public void deleteItem() {

        TestContext.response =
                client.deleteItem(TestContext.itemId);
    }

    @Then("the item is deleted successfully")
    public void verifyItemDeleted() {

        // Verify delete response
        TestContext.response.then()
                .statusCode(200)
                .body("message",
                        equalTo(
                                "Object with id = " +
                                        TestContext.itemId +
                                        " has been deleted."
                        ));

        // Verify item no longer exists
        client.getItem(TestContext.itemId)
                .then()
                .statusCode(404);
    }

    @Given("an item id {string} does not exist")
    public void ensureItemIdDoesNotExist(String id) {
        TestContext.itemId = id;
        TestContext.response = client.deleteItem(id);
        // verify id is either deleted or does not exist
        TestContext.response.then().statusCode(anyOf(equalTo(200), equalTo(404)));
    }

}
