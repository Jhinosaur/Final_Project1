package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CommonPage {

    public SelenideElement navForMe = $$("tbcx-pw-navigation-item a")
            .findBy(text("ჩემთვის"));
    public SelenideElement navCurrency = $("a[href*='treasury-products']");
    public SelenideElement navLocations = $("a[href*='atms'][href*='branches']");
    public SelenideElement burgerButton = $("tbcx-pw-hamburger-menu button");


}
