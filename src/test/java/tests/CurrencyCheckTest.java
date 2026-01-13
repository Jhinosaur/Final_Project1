package tests;

import org.testng.annotations.Test;

public class CurrencyCheckTest extends BaseTest {
    @Test
    public void CurrencyTest(){
        commonSteps.goToCurrencyExchange();
    }
}
