package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CurrencyPage extends CommonPage {

    public final Locator fromAmountInput;
    public final Locator toAmountInput;

    public final Locator rateDescription;

    public CurrencyPage(Page page) {
        super(page);

        Locator calculator = page.locator("tbcx-pw-exchange-rates-calculator").first();

        Locator inputs = calculator.locator("input[id^='tbcx-text-input']");

        this.fromAmountInput = inputs.first();
        this.toAmountInput   = inputs.nth(1);

        this.rateDescription = page.locator(
                "tbcx-pw-exchange-rates-calculator .tbcx-pw-exchange-rates-calculator__description"
        );
    }
}