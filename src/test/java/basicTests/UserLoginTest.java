package basicTests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.UserRequestBuilder;

public class UserLoginTest {

    @Test(priority = 1)
    public void testUserLogin() {
        Response response = UserRequestBuilder.userLogin("admin@gmail.com", "@12345678");
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(UserRequestBuilder.getUserToken(), "Login should return data.token");
    }
}
