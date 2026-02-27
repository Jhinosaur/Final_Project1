package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static data.Constants.FOR_BUSINESS;
import static data.Constants.FOR_ME;

public class CommonPage {
    protected final Page page;

    private final Locator headerNav;

    public final Locator navForMe;
    public final Locator navForBus;

    public final Locator navCurrency;
    public final Locator navLocations;
    public final Locator navPayments;
    public final Locator navConsumerLoan;
    public final Locator navOffers;

    public final Locator burgerButton;

    public CommonPage(Page page) {
        this.page = page;

        this.headerNav = page.locator("tbcx-pw-navigation").first();

        this.navForMe  = headerNav.locator("a[href='/ka']").first();
        this.navForBus = headerNav.locator("a[href='/ka/business']").first();

        this.navCurrency = page.locator("a[href*='treasury-products']").first();
        this.navLocations = page.locator("a[href*='atms'][href*='branches']").first();
        this.navPayments = page.locator("a[href*='business/payment-systems']").first();
        this.navConsumerLoan = page.locator("a[href*='/ka/loans/consumer-loan']").first();
        this.navOffers = page.locator("a[href*='ka/offers']").first();


        this.burgerButton = page.locator("button.tbcx-pw-hamburger-menu__button");
    }
}