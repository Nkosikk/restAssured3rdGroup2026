package userTests;

import com.github.javafaker.Faker;
import commons.Paths;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import requestBuilder.AdminRequestBuilder;
import requestBuilder.UserRequestBuilder;
import utils.ApiResponseHelper;

import java.io.IOException;

import static org.hamcrest.CoreMatchers.equalTo;

public class userRegistrationTest {

    static String firstName;
    static String lastName;
    static String userEmail;
    static String password;
    static String groupId;

    static Faker faker = new Faker();

    @BeforeClass
    public static void setupData() {
        firstName = faker.name().firstName();
        lastName = faker.name().lastName();
        userEmail = "Group3" + faker.internet().emailAddress(); //unique email for each test run
        password = "7654321!";
        groupId = "0d4364c2-3476-44dc-abfb-cc901b254ef2";
    }

    @Test(priority = 1)
    public void userRegistrationTest() {
        Response response = UserRequestBuilder.userRegistration(firstName, lastName, userEmail, password, groupId);
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertNotNull(UserRequestBuilder.getRegisteredUserId(), "Registration should return data.id");
    }

    @Test(priority = 2, dependsOnMethods = "userRegistrationTest")
    public void testAdminLogin() {
        Response response = AdminRequestBuilder.adminLogin();
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 3, dependsOnMethods = "testAdminLogin")
    public void testUserApproval() {
        Response response = AdminRequestBuilder.approveUser();
        ApiResponseHelper.requireJsonResponse(response, "approveUser");
        response.then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test(priority = 4, dependsOnMethods = "testUserApproval")
    public void testUserLoginAfterApproval() {
        UserRequestBuilder.userLogin(userEmail, password)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body("message", equalTo("Login successful"));
    }

    @Test(priority = 5)
    public void userRegistrationSchemaValidationTest() {
        String userEmailSchemaValidation = "SchemaValidation" + faker.internet().emailAddress();
        System.out.println("User email for schema validation test: " + userEmailSchemaValidation);

        Response response = UserRequestBuilder.userRegistration(
                firstName, lastName, userEmailSchemaValidation, password, groupId, false);

        try {
            String savedSchema = java.nio.file.Files.readString(
                    java.nio.file.Paths.get(Paths.JSON_SCHEMA_PATH, "register_user_schema.json")
            );
            System.out.println("Loaded JSON schema:\n" + savedSchema);
        } catch (IOException e) {
            e.printStackTrace();
        }

        Assert.assertEquals(response.getStatusCode(), 201);
        ApiResponseHelper.requireJsonResponse(response, "userRegistrationSchemaValidation");

        String schemaPath = Paths.JSON_SCHEMA_PATH + "register_user_schema.json";
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new java.io.File(schemaPath)));
    }
}
