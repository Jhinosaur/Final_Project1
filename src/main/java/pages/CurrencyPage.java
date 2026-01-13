package pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import pages.CommonPage;

public class CurrencyPage extends CommonPage {

    public final ElementsCollection amountInputs = $$("input[id^='tbcx-text-input']");
    public final SelenideElement swapButton = $("tbcx-pw-exchange-rates-calculator__swap");


}
