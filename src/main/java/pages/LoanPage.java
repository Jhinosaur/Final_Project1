package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoanPage extends CommonPage {

    public final Locator proceedToCalculatorButton;

    public LoanPage(Page page) {
        super(page);
        this.proceedToCalculatorButton = page.locator("a[href*='/ka/loans/consumer-loan/digital'] button");
    }
}