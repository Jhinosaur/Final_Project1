package tests;

import org.testng.annotations.Test;
import steps.CurrencySteps;

public class CurrencyCheckTest extends BaseTest {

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