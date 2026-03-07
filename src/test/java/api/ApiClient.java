package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiClient {

    private static final String BASE_URL =
            "https://apigw.tbcbank.ge/api/v1/sites/pages/";

    public static Response getPage(String pageId) {
        return RestAssured
                .given()
                .queryParam("locale", "ka-GE")
                .when()
                .get(BASE_URL + pageId);
    }
}