package tests;

import org.testng.annotations.Test;
import steps.CommonSteps;
import steps.CurrencySteps;

public class CurrencyCheckTest extends BaseTest {

    @Test
    public void shouldCalculateCurrencyCorrectly() {

        new CommonSteps().goToCurrencyExchange();

        double amount = 137;

        new CurrencySteps()
                .typeFromAmount(String.valueOf((int) amount))
                .waitUntilConversionMatchesRate(amount)
                .assertCalculationIsCorrect(amount);
    }
}
