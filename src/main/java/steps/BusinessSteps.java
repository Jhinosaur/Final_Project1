package steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import pages.BusinessPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static data.Constants.DETAILS;

public class BusinessSteps extends CommonSteps {

    private final BusinessPage businessPage;

    public BusinessSteps(Page page) {
        super(page);
        this.businessPage = new BusinessPage(page);
    }

    //This is unused because I changed it to a visual regression test
    public BusinessSteps goToPosTerminals() {
        hoverForBus().clickPayments();

        Locator detailsBtn = businessPage.posTerminalsButtons
                .filter(new Locator.FilterOptions().setHasText(DETAILS))
                .first();

        assertThat(detailsBtn).isVisible();
        detailsBtn.scrollIntoViewIfNeeded();
        detailsBtn.click();

        return this;
    }
}