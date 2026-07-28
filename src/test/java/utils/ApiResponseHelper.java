package utils;

import io.restassured.response.Response;

public final class ApiResponseHelper {

    private ApiResponseHelper() {
    }

    public static void requireJsonResponse(Response response, String operation) {
        String contentType = response.getContentType();
        if (contentType != null && contentType.toLowerCase().contains("json")) {
            return;
        }
        int status = response.getStatusCode();
        String body = response.getBody().asString();
        if (body.length() > 500) {
            body = body.substring(0, 500) + "...";
        }
        throw new AssertionError(
                operation + " expected JSON response but got status=" + status
                        + ", contentType=" + contentType + ", body=" + body);
    }

    public static String readJsonString(Response response, String jsonPath) {
        return response.jsonPath().getString(jsonPath);
    }
}
