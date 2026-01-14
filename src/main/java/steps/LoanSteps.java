package steps;

import pages.LoanPage;

import static com.codeborne.selenide.Condition.*;

public class LoanSteps {

    private final LoanPage loanPage = new LoanPage();

    public LoanSteps clickProceedToCalculator() {
        loanPage.proceedToCalculatorButton
                .scrollIntoView("{block:'center'}")
                .shouldBe(visible, enabled)
                .click();
        return this;
    }
}
