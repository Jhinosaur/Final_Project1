package tests;

import org.testng.annotations.Test;
import steps.CurrencySteps;

public class CurrencyCheckTest extends BaseTest {
    @Test
    public void CurrencyTest(){
        commonSteps.goToCurrencyExchange();
        new CurrencySteps()
                .typeFromAmount("10")
                .waitUntilConvertedNotZero()
                .assertConvertedIsNotEmptyOrZero();
    }
}
