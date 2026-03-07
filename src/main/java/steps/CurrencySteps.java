package steps;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import org.testng.Assert;
import pages.CurrencyPage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.lang.Math.abs;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CurrencySteps extends CommonSteps {

    private final CurrencyPage currencyPage;

    public CurrencySteps(Page page) {
        super(page);
        this.currencyPage = new CurrencyPage(page);
    }

    @Step("Type amount in FROM field: {value}")
    public CurrencySteps typeFromAmount(String value) {
        assertThat(currencyPage.fromAmountInput).isVisible();
        currencyPage.fromAmountInput.scrollIntoViewIfNeeded();
        currencyPage.fromAmountInput.fill(value);
        currencyPage.fromAmountInput.press("Enter");
        return this;
    }

    @Step("Wait until conversion matches exchange rate for input: {inputAmount}")
    public CurrencySteps waitUntilConversionMatchesRate(double inputAmount) {
        assertThat(currencyPage.rateDescription).isVisible();

        double rate = readRateFromDescription(currencyPage.rateDescription.textContent());
        double expected = inputAmount * rate;

        long deadline = System.currentTimeMillis() + 10_000;
        while (System.currentTimeMillis() < deadline) {
            String raw = currencyPage.toAmountInput.inputValue();
            double actual = parseNumber(raw);

            if (abs(actual - expected) <= 0.02) return this;
            page.waitForTimeout(200);
        }

        throw new AssertionError("Conversion did not match expected value within tolerance.");
    }

    @Step("Verify currency calculation is correct for input: {inputAmount}")
    public CurrencySteps assertCalculationIsCorrect(double inputAmount) {
        double rate = readRateFromDescription(currencyPage.rateDescription.textContent());
        double actual = parseNumber(currencyPage.toAmountInput.inputValue());
        double expected = inputAmount * rate;

        Assert.assertEquals(actual, expected, 0.02);
        return this;
    }

    private double readRateFromDescription(String text) {
        if (text == null) return 0.0;

        Matcher m = Pattern.compile("=\\s*([0-9]+(?:[\\.,][0-9]+)?)").matcher(text);
        if (!m.find()) return 0.0;

        return parseNumber(m.group(1));
    }

    private double parseNumber(String raw) {
        if (raw == null) return 0.0;
        String cleaned = raw.replaceAll("[^0-9,.-]", "").replace(",", ".");
        if (cleaned.isEmpty()) return 0.0;
        return Double.parseDouble(cleaned);
    }
}