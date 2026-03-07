package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class BusinessPage extends CommonPage {
    public final Locator posTerminalsButtons;

    public BusinessPage(Page page) {
        super(page);
        this.posTerminalsButtons = page.locator("a[href*='business/payment-systems/pos-terminals'] button");
    }
}