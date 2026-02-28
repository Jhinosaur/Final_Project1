package tests;

import io.qameta.allure.*;
import org.testng.annotations.Test;
import steps.CalculatorSteps;
import steps.LoanSteps;

@Epic("TBC Bank")
@Feature("Loan Calculator")
public class LoanCalculatorTest extends BaseTest {

    @Story("User uses loan calculator to check the loan numbers")
    @Severity(SeverityLevel.CRITICAL)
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