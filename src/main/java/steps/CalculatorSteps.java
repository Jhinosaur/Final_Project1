package steps;

import com.codeborne.selenide.SelenideElement;
import org.testng.Assert;
import pages.CalculatorPage;

import static com.codeborne.selenide.Condition.*;

public class CalculatorSteps {

    private final CalculatorPage page = new CalculatorPage();

    private SelenideElement amountInput() {
        return page.numberInputs.get(0);
    }

    private SelenideElement durationInput() {
        return page.numberInputs.get(1);
    }

    public CalculatorSteps shouldBeOpened() {
        page.root.shouldBe(visible);
        page.monthlyPaymentLabel.shouldBe(visible);
        page.monthlyPaymentValue.shouldBe(visible);
        return this;
    }

    public CalculatorSteps setAmount(int amount) {
        amountInput().scrollIntoView(true).shouldBe(visible, enabled).clear();
        amountInput().setValue(String.valueOf(amount)).pressEnter();
        return this;
    }

    public CalculatorSteps setDurationMonths(int months) {
        durationInput().scrollIntoView(true).shouldBe(visible, enabled).clear();
        durationInput().setValue(String.valueOf(months)).pressEnter();
        return this;
    }

    public double readMonthlyPayment() {
        String raw = page.monthlyPaymentValue.shouldBe(visible).getText();
        return parseNumber(raw);
    }

    public CalculatorSteps assertMonthlyPaymentPositive() {
        Assert.assertTrue(readMonthlyPayment() > 0.0);
        return this;
    }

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
                .compile("(\\d[\\d\\s]*([\\.,]\\d+)?)")
                .matcher(normalized);

        if (!m.find()) return 0.0;

        String number = m.group(1)
                .replace(" ", "")
                .replace(",", ".");

        return Double.parseDouble(number);
    }


}
