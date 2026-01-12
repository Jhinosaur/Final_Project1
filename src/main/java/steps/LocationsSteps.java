package steps;

import com.codeborne.selenide.SelenideElement;
import pages.LocationsPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;

public class LocationsSteps {

    public LocationsPage locationsPage = new LocationsPage();

    public void shouldBeOpened() {
        locationsPage.root.shouldBe(visible);
        locationsPage.cityDropdown.shouldBe(visible);
        locationsPage.tabMenu.shouldBe(visible);
    }



    public void selectCity(String cityName) {
        locationsPage.cityDropdownSelectedValue.shouldBe(visible).click();

        $$("tbcx-dropdown-popover-item div.tbcx-dropdown-popover-item__title-container")
                .findBy(text(cityName))
                .shouldBe(visible)
                .click();

        locationsPage.cityDropdownSelectedValue.shouldHave(text(cityName));
    }



    public void clickTab(String tabTextGeo) {
        locationsPage.tabItems.findBy(text(tabTextGeo)).shouldBe(visible).click();
    }

    public void shouldHaveResults() {
        locationsPage.cards.first().shouldBe(visible);
    }
}
