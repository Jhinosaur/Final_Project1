package steps;

import com.codeborne.selenide.*;
import org.testng.Assert;
import pages.CurrencyPage;

import static com.codeborne.selenide.Condition.*;


public class CurrencySteps {

    private final CurrencyPage page = new CurrencyPage();

    private SelenideElement fromAmount() {
        return page.amountInputs.get(0);
    }

    private SelenideElement toAmount() {
        return page.amountInputs.get(1);
    }

    public CurrencySteps typeFromAmount(String value) {
        fromAmount()
                .scrollIntoView(true)
                .shouldBe(visible, enabled)
                .clear();

        fromAmount().sendKeys(value);
        fromAmount().pressEnter();

        return this;
    }

    public CurrencySteps waitUntilConvertedNotZero() {
        toAmount()
                .shouldBe(visible)
                .shouldNotHave(value("0"));

        return this;
    }

    public CurrencySteps assertConvertedIsNotEmptyOrZero() {
        String converted = toAmount().shouldBe(visible).getValue();

        Assert.assertNotNull(converted, "Converted amount should not be null");
        Assert.assertFalse(converted.trim().isEmpty(), "Converted amount should not be empty");
        Assert.assertNotEquals(converted.trim(), "0", "Converted amount should not be zero");

        return this;
    }


    public CurrencySteps assertConvertedChangedFrom(String previousValue) {
        toAmount().shouldBe(visible).shouldNotHave(value(previousValue));
        return this;
    }

    public String getConvertedValue() {
        return toAmount().shouldBe(visible).getValue();
    }
}
