package steps;

import pages.CommonPage;

import static com.codeborne.selenide.Condition.visible;

public class CommonSteps {

    public CommonPage commonPage = new CommonPage();

    public CommonSteps hoverForMe() {
        commonPage.navForMe.shouldBe(visible).hover();
        return this;
    }

    public CommonSteps hoverForBus() {
        commonPage.navForBus.shouldBe(visible).hover();
        return this;
    }

    public CommonSteps clickPayments() {
        commonPage.navPayments.shouldBe(visible).click();
        return this;
    }

    public CommonSteps clickLocations() {
        commonPage.navLocations.shouldBe(visible).click();
        return this;
    }

    public CommonSteps clickCurrency() {
        commonPage.navCurrency.shouldBe(visible).click();
        return this;
    }

    public CommonSteps goToCurrencyExchange() {
        return hoverForMe().clickCurrency();
    }

    public CommonSteps goToLocations() {
        return hoverForMe().clickLocations();
    }

    public CommonSteps hoverLoans() {
        commonPage.navLoans.shouldBe(visible).hover();
        return this;
    }

    public CommonSteps clickConsumerLoan() {
        commonPage.navConsumerLoan.shouldBe(visible).click();
        return this;
    }

    public CommonSteps goToConsumerLoan() {
        return hoverForMe()
                .hoverLoans()
                .clickConsumerLoan();
    }


}
