package steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import io.qameta.allure.Step;
import pages.CommonPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CommonSteps {

    protected final Page page;
    protected final CommonPage commonPage;

    public CommonSteps(Page page) {
        this.page = page;
        this.commonPage = new CommonPage(page);
    }

    public CommonSteps hoverForMe() {
        if (commonPage.burgerButton.isVisible()) {

            commonPage.burgerButton.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(10000));

            commonPage.burgerButton.click();

            Locator forMe = page.getByText("ჩემთვის");
            forMe.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(10000));

            forMe.click();

        } else {

            assertThat(commonPage.navForMe).isVisible();
            commonPage.navForMe.hover();

            assertThat(page.locator("tbcx-pw-mega-menu")).isVisible();
        }

        return this;
    }

    public CommonSteps clickCurrency() {
        assertThat(commonPage.navCurrency).isVisible();
        commonPage.navCurrency.click();
        return this;
    }

    @Step("Navigate to Currency Exchange page")
    public CommonSteps goToCurrencyExchange() {
        return hoverForMe().clickCurrency();
    }

    public CommonSteps hoverForBus() {
        assertThat(commonPage.navForBus).isVisible();
        commonPage.navForBus.hover();
        return this;
    }

    public CommonSteps clickPayments() {
        assertThat(commonPage.navPayments).isVisible();
        commonPage.navPayments.click();
        return this;
    }

    public CommonSteps clickLocations() {
        assertThat(commonPage.navLocations).isVisible();
        commonPage.navLocations.click();
        return this;
    }

    public CommonSteps clickOffers() {
        assertThat(commonPage.navOffers).isVisible();
        commonPage.navOffers.click();
        return this;
    }


    @Step("Navigate to Locations page")
    public CommonSteps goToLocations() {
        return hoverForMe().clickLocations();
    }

    public CommonSteps clickConsumerLoan() {
        assertThat(commonPage.navConsumerLoan).isVisible();
        commonPage.navConsumerLoan.click();
        return this;
    }

    @Step("Navigate to Consumer Loan page")
    public CommonSteps goToConsumerLoan() {
        return hoverForMe().clickConsumerLoan();
    }
}