package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LocationsPage extends CommonPage {

    public final Locator root;
    public final Locator cityDropdown;
    public final Locator cityDropdownSelectedValue;

    public final Locator tabMenu;
    public final Locator tabItems;

    public final Locator cards;
    public final Locator cityItems;

    public final Locator locationSearchInput;
    public final Locator mapWrapper;
    public final Locator locationCards;

    public LocationsPage(Page page) {
        super(page);

        this.root = page.locator("app-atm-branches");
        this.cityDropdown = page.locator("tbcx-dropdown-selector");
        this.cityDropdownSelectedValue = page.locator("tbcx-dropdown-selector div.tbcx-label-selected-container");

        this.tabMenu = page.locator("tbcx-pw-tab-menu");
        this.tabItems = page.locator("tbcx-pw-tab-menu *");

        this.cards = page.locator(
                "div.tbcx-pw-atm-branches-section__list .tbcx-pw-atm-branches-section__item, " +
                        "div.tbcx-pw-atm-branches-section__list [class*='item']"
        );

        this.cityItems = page.locator("tbcx-dropdown-popover-item div.tbcx-dropdown-popover-item__title-container");

        this.locationSearchInput = page.locator("input.search-input");
        this.mapWrapper = page.locator(".tbcx-pw-atm-branches-section__map-wrapper");
        this.locationCards = page.locator(".tbcx-pw-atm-branches-section__list-item");
    }
}