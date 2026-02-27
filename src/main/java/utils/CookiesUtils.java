package utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

import static data.Constants.BASE_URL;

public class CookiesUtils {

    private static final String ACCEPT_BTN =
            "div.tbcx-pw-cookie-consent__actions button.primary";

    public static void openBaseAndAcceptCookies(Page page) {
        page.navigate(BASE_URL);

        Locator accept = page.locator(ACCEPT_BTN);
        if (accept.count() > 0) {
            try {
                accept.first().click(new Locator.ClickOptions().setTimeout(3000));
            } catch (Exception ignored) { }
        }
    }
}