package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class LocationsPage extends CommonPage {

    public SelenideElement root = $("app-atm-branches");
    public SelenideElement cityDropdown = $("tbcx-dropdown-selector");
    public SelenideElement cityDropdownSelectedValue = $("tbcx-dropdown-selector div.tbcx-label-selected-container");

    public SelenideElement tabMenu = $("tbcx-pw-tab-menu");
    public ElementsCollection tabItems = $$("tbcx-pw-tab-menu *");

    public ElementsCollection cards =
            $$("div.tbcx-pw-atm-branches-section__list .tbcx-pw-atm-branches-section__item, " +
                    "div.tbcx-pw-atm-branches-section__list [class*='item']");
    public ElementsCollection city = $$("tbcx-dropdown-popover-item div.tbcx-dropdown-popover-item__title-container");

    public final SelenideElement locationSearchInput =
            $("input.search-input");
    public final SelenideElement mapWrapper =
            $(".tbcx-pw-atm-branches-section__map-wrapper");
    public final ElementsCollection locationCards =
            $$(".tbcx-pw-atm-branches-section__list-wrapper app-atm-branches-section-list-item");


}
