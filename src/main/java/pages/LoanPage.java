package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class LoanPage extends CommonPage {

    public final SelenideElement proceedToCalculatorButton =
            $("a[href*='/ka/loans/consumer-loan/digital'] button");
}
