package steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import pages.LocationsPage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LocationsSteps extends CommonSteps {

    public final LocationsPage locationsPage;

    public LocationsSteps(Page page) {
        super(page);
        this.locationsPage = new LocationsPage(page);
    }

    @Step("Verify Locations page is opened")
    public void shouldBeOpened() {
        assertThat(locationsPage.root).isVisible();
        assertThat(locationsPage.cityDropdown).isVisible();
        assertThat(locationsPage.tabMenu).isVisible();
    }

    @Step("Select city: {cityName}")
    public void selectCity(String cityName) {
        locationsPage.cityDropdownSelectedValue.click();

        Locator option = locationsPage.cityItems
                .filter(new Locator.FilterOptions().setHasText(cityName))
                .first();

        assertThat(option).isVisible();
        option.click();

        assertThat(locationsPage.cityDropdownSelectedValue).containsText(cityName);
    }

    @Step("Click tab: {tabTextGeo}")
    public void clickTab(String tabTextGeo) {
        Locator tab = locationsPage.tabItems
                .filter(new Locator.FilterOptions().setHasText(tabTextGeo))
                .first();

        assertThat(tab).isVisible();
        tab.click();
    }

    public void shouldHaveResults() {
        assertThat(locationsPage.cards.first()).isVisible();
    }

    public LocationsSteps clearSearch() {
        assertThat(locationsPage.locationSearchInput).isVisible();
        locationsPage.locationSearchInput.fill("");
        return this;
    }

    public LocationsSteps typeSearch(String textToType) {
        assertThat(locationsPage.locationSearchInput).isVisible();
        locationsPage.locationSearchInput.fill(textToType);
        return this;
    }

    public LocationsSteps submitSearch() {
        locationsPage.locationSearchInput.press("Enter");
        return this;
    }

    public LocationsSteps waitListHasResults() {

        assertThat(locationsPage.locationCards.first())
                .isVisible(new LocatorAssertions.IsVisibleOptions()
                        .setTimeout(10000));

        return this;
    }

    public LocationsSteps waitMapIsRendered() {
        assertThat(locationsPage.mapWrapper).isVisible();
        return this;
    }

    @Step("Search for location: {location}")
    public LocationsSteps searchDesiredLocation(String location) {
        return clearSearch()
                .typeSearch(location)
                .submitSearch()
                .waitListHasResults()
                .waitMapIsRendered();
    }

    @Step("Get results count")
    public int getResultsCount() {
        return locationsPage.locationCards.count();
    }
}