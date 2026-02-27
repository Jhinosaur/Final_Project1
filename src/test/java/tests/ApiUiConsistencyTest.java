package tests;

import api.ApiClient;
import api.models.PageResponse;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ApiUiConsistencyTest extends BaseTest {

    @Test
    public void consumerLoan_api_shouldMatchUI() {

        Response response =
                ApiClient.getPage("4y4ZHuVsbZGrdtU9hV8jn2");

        PageResponse pageResponse =
                response.as(PageResponse.class);

        String apiTitle =
                pageResponse.sectionComponents.get(0).inputs.title;

        String apiListItem =
                pageResponse.sectionComponents.get(0).inputs.list.get(0).label;

        page.navigate("https://tbcbank.ge/ka/loans/consumer-loan");

        assertThat(
                page.getByRole(
                        AriaRole.HEADING,
                        new Page.GetByRoleOptions()
                                .setName(apiTitle)
                                .setExact(true)
                )
        ).isVisible();

        assertThat(
                page.getByRole(
                        AriaRole.LISTITEM,
                        new Page.GetByRoleOptions()
                                .setName(apiListItem)
                )
        ).isVisible();
    }
}