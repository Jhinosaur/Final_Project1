package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static data.Constants.MONTHLY;

public class CalculatorPage extends CommonPage {

    public final SelenideElement root =
            $("app-calculator, tbcx-pw-calculator");

    public final ElementsCollection numberInputs =
            $$("input[type='number']");

    public final SelenideElement monthlyPaymentLabel =
            $(byText(MONTHLY));

    public final SelenideElement monthlyPaymentValue =
            monthlyPaymentLabel.closest("div").$("div.tbcx-pw-calculated-info__number");
}
