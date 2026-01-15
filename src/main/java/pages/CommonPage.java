package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CommonPage {

    public SelenideElement navForMe = $$("tbcx-pw-navigation-item a")
            .findBy(text("ჩემთვის"));
    public SelenideElement navForBus = $$("tbcx-pw-navigation-item a")
            .findBy(text("ჩემი ბიზნესისთვის"));
    public SelenideElement navCurrency = $("a[href*='treasury-products']");
    public SelenideElement navLocations = $("a[href*='atms'][href*='branches']");
    public SelenideElement navPayments = $("a[href*='business/payment-systems']");

    public SelenideElement navLoans = $$("tbcx-pw-navigation-item a").findBy(text("სესხები"));

    public SelenideElement navConsumerLoan = $("a[href*='/ka/loans/consumer-loan']");

    public SelenideElement burgerButton = $("tbcx-pw-hamburger-menu button");


}
