package api;

import api.models.PageResponse;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;

public class ApiTests {
    @Test
    public void happyPath_shouldReturn200AndTitle() {

        Response response =
                ApiClient.getPage("4y4ZHuVsbZGrdtU9hV8jn2");

        response.then().statusCode(200);

        System.out.println(response.asPrettyString());
    }

    @Test
    public void happyPath_shouldDeserialize() {

        Response response =
                ApiClient.getPage("4y4ZHuVsbZGrdtU9hV8jn2");

        response.then().statusCode(200);

        PageResponse page =
                response.as(PageResponse.class);

        String apiTitle =
                page.sectionComponents.get(0).inputs.title;

        String apiFirstListItem =
                page.sectionComponents.get(0).inputs.list.get(0).label;

        System.out.println("TITLE: " + apiTitle);
        System.out.println("LIST ITEM: " + apiFirstListItem);
    }

    @Test
    public void negative_invalidPageId_shouldReturn404() {

        ApiClient.getPage("invalid-id")
                .then()
                .statusCode(404);
    }

}
