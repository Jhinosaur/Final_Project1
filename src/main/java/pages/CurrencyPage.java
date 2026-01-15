package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CurrencyPage extends CommonPage {

    public final ElementsCollection amountInputs =
            $$("input[id^='tbcx-text-input']");

    public final SelenideElement exchangeRateValue =
            $("div.tbcx-pw-popular-currencies__body");
}
