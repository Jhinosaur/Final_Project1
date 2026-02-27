package steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import pages.OffersPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class OffersSteps extends CommonSteps {

    private final OffersPage offersPage;

    public OffersSteps(Page page) {
        super(page);
        this.offersPage = new OffersPage(page);
    }

    public void openOffersPage() {
        hoverForMe();
        clickOffers();
        assertThat(offersPage.readMoreButton).isVisible();
        offersPage.readMoreButton.click();
    }

    public void selectFilterByLabel(String labelText) {

        int before = getOffersCount();

        Locator label = offersPage.filterLabels
                .filter(new Locator.FilterOptions().setHasText(labelText))
                .first();

        assertThat(label).isVisible();
        label.click();

        assertThat(offersPage.offerCards.first()).isVisible();
    }

    public int getOffersCount() {
        return offersPage.offerCards.count();
    }
}