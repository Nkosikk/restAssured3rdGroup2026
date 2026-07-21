package requestBuilder;

import io.restassured.response.Response;
import payloadBuilder.UserPayload;
import utils.ApiResponseHelper;

import static commons.Paths.BASE_URL;
import static io.restassured.RestAssured.given;

public class UserRequestBuilder {

    private static String registeredUserId;
    private static String userToken;

    public static String getRegisteredUserId() {
        return registeredUserId;
    }

    public static String getUserToken() {
        return userToken;
    }

    public static Response userRegistration(String firstName, String lastName, String email, String password, String groupId) {
        return userRegistration(firstName, lastName, email, password, groupId, true);
    }

    public static Response userRegistration(String firstName, String lastName, String email, String password, String groupId,
                                            boolean storeRegisteredUserId) {

        String apiPath = "/APIDEV/register";
        Response response = given()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .header("Content-Type", "application/json")
                .body(UserPayload.registerUserPayload(firstName, lastName, email, password, groupId))
                .when()
                .post()
                .then()
                .extract().response();

        if (storeRegisteredUserId && response.getStatusCode() == 201) {
            ApiResponseHelper.requireJsonResponse(response, "userRegistration");
            registeredUserId = ApiResponseHelper.readJsonString(response, "data.id");
        }
        return response;
    }

    public static Response userLogin(String email, String password) {

        String apiPath = "/APIDEV/login";
        Response response = given()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .header("Content-Type", "application/json")
                .body(UserPayload.userLoginPayload(email, password))
                .when()
                .post()
                .then()
                .extract().response();

        if (response.getStatusCode() == 200) {
            ApiResponseHelper.requireJsonResponse(response, "userLogin");
            userToken = ApiResponseHelper.readJsonString(response, "data.token");
        }
        return response;
    }
}
