package utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

import static data.Constants.BASE_URL;

public class CookiesUtils {

    public static void openBaseAndAcceptCookies(Page page) {
        page.navigate(BASE_URL);

        Locator acceptButton =
                page.getByRole(
                        AriaRole.BUTTON,
                        new Page.GetByRoleOptions()
                                .setName("თანხმობა")
                                .setExact(true)
                );

        try {
            acceptButton.waitFor(
                    new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.VISIBLE)
                            .setTimeout(5000)
            );

            acceptButton.click();
        } catch (Exception ignored) {
        }
    }
}