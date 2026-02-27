package tests;

import org.testng.annotations.Test;
import steps.CalculatorSteps;
import steps.LoanSteps;

public class LoanCalculatorTest extends BaseTest {

    @Test
    public void shouldEstimateMonthlyPaymentBasedOnAmountAndDuration() {
        commonSteps.goToConsumerLoan();

        new LoanSteps(page).clickProceedToCalculator();

        new CalculatorSteps(page)
                .shouldBeOpened()
                .setAmount(12000)
                .setDurationMonths(48)
                .assertMonthlyPaymentPositive()
                .assertLongerDurationGivesLowerPayment(12000, 12, 48);
    }
}