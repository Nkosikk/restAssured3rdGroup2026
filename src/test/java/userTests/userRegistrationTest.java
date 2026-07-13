package userTests;

import io.restassured.response.Response;
import org.junit.Assert;
import org.junit.Test;
import requestBuilder.UserRequestBuilder;

public class userRegistrationTest {

    static String firstName = "John";
    static String lastName = "Doe";
    static String userEmail = "johndoe" + System.currentTimeMillis() + "@example.com";
    static String password = "Password123!";
    static String groupId = "0d4364c2-3476-44dc-abfb-cc901b254ef2";

//    public static void setupData(){
//        firstName = "John";
//        lastName = "Doe";
//        userEmail = "johndoe" + System.currentTimeMillis() + "@example.com"; //unique email for each test run
//        password = "Password123!";
//        groupId = "0d4364c2-3476-44dc-abfb-cc901b254ef2";
//    }

    @Test
    public void userRegistrationTest() {
        Response response = UserRequestBuilder.userRegistration(firstName, lastName, userEmail, password, groupId);
        response.then().log().all();

        //Assert.assertEquals(response.);

        response.then()
                .body("message", org.hamcrest.Matchers.equalTo("Registration submitted successfully. Your account is pending admin approval."));
    }

}
