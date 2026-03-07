package steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import pages.OffersPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class OffersSteps extends CommonSteps {

    private final OffersPage offersPage;

    public OffersSteps(Page page) {
        super(page);
        this.offersPage = new OffersPage(page);
    }

    @Step("Open Offers page")
    public void openOffersPage() {
        hoverForMe();
        clickOffers();
        assertThat(offersPage.readMoreButton).isVisible();
        offersPage.readMoreButton.click();
    }

    @Step("Select filter by label: {labelText}")
    public void selectFilterByLabel(String labelText) {

        int before = getOffersCount();

        Locator label = offersPage.filterLabels
                .filter(new Locator.FilterOptions().setHasText(labelText))
                .first();

        assertThat(label).isVisible();
        label.click();

        assertThat(offersPage.offerCards.first()).isVisible();
    }

    @Step("Get current offers count")
    public int getOffersCount() {
        return offersPage.offerCards.count();
    }
}