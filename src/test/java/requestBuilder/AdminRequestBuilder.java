package requestBuilder;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utils.ApiResponseHelper;

import static commons.Paths.BASE_URL;
import static io.restassured.RestAssured.given;

public class AdminRequestBuilder {

    public static String adminUsername = "admin@gmail.com";
    public static String adminPassword = "@12345678";
    public static String adminToken;


    public static Response adminLogin() {
        Response response = UserRequestBuilder.userLogin(adminUsername, adminPassword);
        if (response.getStatusCode() == 200) {
            ApiResponseHelper.requireJsonResponse(response, "adminLogin");
            adminToken = ApiResponseHelper.readJsonString(response, "data.token");
        }
        return response;
    }

    public static Response approveUser() {
        return approveUser(UserRequestBuilder.getRegisteredUserId());
    }

    public static Response approveUser(String userId) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalStateException(
                    "Cannot approve user: registered user id is missing. Ensure registration returned 201 with data.id.");
        }

        String apiPath = "/APIDEV/admin/users/" + userId + "/approve";
        return given()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .contentType(ContentType.JSON)
                .body("{}")
                .header("Authorization", "Bearer " + adminToken)
                .log().all()
                .when()
                .put()
                .then()
                .extract().response();
    }

}
