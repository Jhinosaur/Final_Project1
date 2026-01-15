package steps;

import com.codeborne.selenide.SelenideElement;
import org.testng.Assert;
import pages.CommonPage;
import pages.CurrencyPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.Wait;
import static java.lang.Math.abs;

public class CurrencySteps extends CommonSteps {

    private final CurrencyPage page = new CurrencyPage();

    private SelenideElement fromAmount() {
        return page.amountInputs.get(0);
    }

    private SelenideElement toAmount() {
        return page.amountInputs.get(1);
    }

    public CurrencySteps typeFromAmount(String value) {
        fromAmount()
                .scrollIntoView("{block:'center'}")
                .shouldBe(visible, enabled)
                .clear();

        fromAmount().sendKeys(value);
        fromAmount().pressEnter();
        return this;
    }

    public CurrencySteps waitUntilConversionMatchesRate(double inputAmount) {
        double rate = parseNumber(page.exchangeRateValue.shouldBe(visible).getText());
        double expected = inputAmount * rate;

        Wait().until(driver -> {
            String raw = toAmount().shouldBe(visible).getValue();
            double actual = parseNumber(raw);
            return abs(actual - expected) <= 0.02;
        });

        return this;
    }

    public CurrencySteps assertCalculationIsCorrect(double inputAmount) {
        double rate = parseNumber(page.exchangeRateValue.shouldBe(visible).getText());
        double actual = parseNumber(toAmount().shouldBe(visible).getValue());
        double expected = inputAmount * rate;

        Assert.assertEquals(actual, expected, 0.02);
        return this;
    }

    private double parseNumber(String raw) {
        if (raw == null) return 0.0;
        String cleaned = raw.replaceAll("[^0-9,.-]", "").replace(",", ".");
        if (cleaned.isEmpty()) return 0.0;
        return Double.parseDouble(cleaned);
    }
}
