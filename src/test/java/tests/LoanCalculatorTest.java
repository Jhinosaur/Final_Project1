package tests;

import org.testng.annotations.Test;
import steps.CalculatorSteps;
import steps.CommonSteps;
import steps.LoanSteps;

public class LoanCalculatorTest extends BaseTest {

    @Test
    public void shouldEstimateMonthlyPaymentBasedOnAmountAndDuration() {

        new CommonSteps()
                .goToConsumerLoan();

        new LoanSteps()
                .clickProceedToCalculator();

        new CalculatorSteps()
                .shouldBeOpened()
                .setAmount(12000)
                .setDurationMonths(48)
                .assertMonthlyPaymentPositive()
                .assertLongerDurationGivesLowerPayment(12000, 12, 48);
    }
}
