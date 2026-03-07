package steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import org.testng.Assert;
import pages.CalculatorPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CalculatorSteps {

    private final Page page;
    private final CalculatorPage calculatorPage;

    public CalculatorSteps(Page page) {
        this.page = page;
        this.calculatorPage = new CalculatorPage(page);
    }

    private Locator amountInput() {
        return calculatorPage.numberInputs.nth(0);
    }

    private Locator durationInput() {
        return calculatorPage.numberInputs.nth(1);
    }

    @Step("Open loan calculator")
    public CalculatorSteps shouldBeOpened() {
        assertThat(calculatorPage.root).isVisible();
        assertThat(calculatorPage.monthlyPaymentValue).isVisible();
        return this;
    }

    @Step("Set loan amount to {amount}")
    public CalculatorSteps setAmount(int amount) {
        assertThat(amountInput()).isVisible();
        amountInput().scrollIntoViewIfNeeded();
        amountInput().fill(String.valueOf(amount));
        amountInput().press("Enter");
        return this;
    }

    @Step("Set duration to {months} months")
    public CalculatorSteps setDurationMonths(int months){
        assertThat(durationInput()).isVisible();
        durationInput().scrollIntoViewIfNeeded();
        durationInput().fill(String.valueOf(months));
        durationInput().press("Enter");
        return this;
    }

    public double readMonthlyPayment() {
        assertThat(calculatorPage.monthlyPaymentValue).isVisible();
        String raw = calculatorPage.monthlyPaymentValue.textContent();
        return parseNumber(raw);
    }

    @Step("Assert monthly payment is positive")
    public CalculatorSteps assertMonthlyPaymentPositive(){
        Assert.assertTrue(readMonthlyPayment() > 0.0);
        return this;
    }

    @Step("Verify longer duration gives lower payment")
    public CalculatorSteps assertLongerDurationGivesLowerPayment(int amount, int shortMonths, int longMonths) {
        setAmount(amount).setDurationMonths(shortMonths);
        double shortPay = readMonthlyPayment();

        setDurationMonths(longMonths);
        double longPay = readMonthlyPayment();

        Assert.assertTrue(longPay <= shortPay);
        return this;
    }

    private double parseNumber(String raw) {
        if (raw == null) return 0.0;

        String normalized = raw.replaceAll("\\s+", " ").trim();

        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile("(\\d[\\d\\s]*([\\.]\\d+)?)")
                .matcher(normalized);

        if (!m.find()) return 0.0;

        String number = m.group(1)
                .replace(" ", "")
                .replace(",", ".");

        return Double.parseDouble(number);
    }
}