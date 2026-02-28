package steps;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import pages.LoanPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoanSteps {

    private final Page page;
    private final LoanPage loanPage;

    public LoanSteps(Page page) {
        this.page = page;
        this.loanPage = new LoanPage(page);
    }

    @Step("Proceed to the calculator page")
    public LoanSteps clickProceedToCalculator() {
        assertThat(loanPage.proceedToCalculatorButton).isVisible();
        loanPage.proceedToCalculatorButton.scrollIntoViewIfNeeded();
        loanPage.proceedToCalculatorButton.click();
        return this;
    }
}