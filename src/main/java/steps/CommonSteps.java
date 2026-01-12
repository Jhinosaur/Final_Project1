package steps;

import pages.CommonPage;

import static com.codeborne.selenide.Condition.visible;

public class CommonSteps {

    public CommonPage commonPage = new CommonPage();

    public CommonSteps hoverForMe() {
        commonPage.navForMe.shouldBe(visible).hover();
        return this;
    }

    public CommonSteps clickLocations() {
        commonPage.navLocations.shouldBe(visible).click();
        return this;
    }

    public CommonSteps goToLocations() {
        return hoverForMe().clickLocations();
    }
}
