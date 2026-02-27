package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class OffersPage {

    private final Page page;

    public final Locator readMoreButton;
    public final Locator offerCards;

    public final Locator filterLabels;

    public OffersPage(Page page) {
        this.page = page;

        this.readMoreButton = page.locator("text=ვრცლად").first();
        this.offerCards = page.locator("a[href*='/ka/offers/all-offers/']");
        this.filterLabels = page.locator("div.filter-item__label");
    }
}