package tests;

import io.qameta.allure.*;
import org.testng.annotations.Test;
import steps.CurrencySteps;

@Epic("TBC Bank")
@Feature("Currency Exchange")
public class CurrencyCheckTest extends BaseTest {

    @Story("Conversion Calculation")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void shouldCalculateCurrencyCorrectly() {
        commonSteps.goToCurrencyExchange();

        double amount = 137;

        new CurrencySteps(page)
                .typeFromAmount(String.valueOf((int) amount))
                .waitUntilConversionMatchesRate(amount)
                .assertCalculationIsCorrect(amount);
    }
}