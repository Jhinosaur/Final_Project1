package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static data.Constants.MONTHLY;

public class CalculatorPage extends CommonPage {

    public final Locator root;
    public final Locator numberInputs;

    public final Locator monthlyPaymentValue;

    public CalculatorPage(Page page) {
        super(page);

        this.root = page.locator("tbcx-pw-calculator");

        this.numberInputs = root.locator("input[type='number']");

        this.monthlyPaymentValue =
                root.locator("div.tbcx-pw-calculated-info__number")
                        .first();
    }
}