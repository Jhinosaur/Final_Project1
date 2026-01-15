package steps;

import com.codeborne.selenide.SelenideElement;
import pages.LocationsPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;

public class LocationsSteps extends CommonSteps{

    public LocationsPage locationsPage = new LocationsPage();

    public void shouldBeOpened() {
        locationsPage.root.shouldBe(visible);
        locationsPage.cityDropdown.shouldBe(visible);
        locationsPage.tabMenu.shouldBe(visible);
    }



    public void selectCity(String cityName) {
        locationsPage.cityDropdownSelectedValue.shouldBe(visible).click();

        locationsPage.city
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

    //second
    public LocationsSteps clearSearch() {
        locationsPage.locationSearchInput
                .scrollIntoView("{block:'center'}")
                .shouldBe(visible, enabled)
                .clear();
        return this;
    }

    public LocationsSteps typeSearch(String textToType) {
        locationsPage.locationSearchInput
                .shouldBe(visible, enabled)
                .setValue(textToType);
        return this;
    }

    public LocationsSteps submitSearch() {
        locationsPage.locationSearchInput.pressEnter();
        return this;
    }

    public LocationsSteps waitListHasResults() {
        locationsPage.locationCards.first().shouldBe(visible);
        return this;
    }

    public LocationsSteps waitMapIsRendered() {
        locationsPage.mapWrapper.shouldBe(visible);
        return this;
    }

    public LocationsSteps searchDesiredLocation(String location) {
        return clearSearch()
                .typeSearch(location)
                .submitSearch()
                .waitListHasResults()
                .waitMapIsRendered();
    }

}
