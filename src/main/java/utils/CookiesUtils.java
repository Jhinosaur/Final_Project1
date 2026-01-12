package utils;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;
import static data.Constants.BASE_URL;

public class CookiesUtils {

    public static void openBaseAndAcceptCookies() {
        open(BASE_URL);

        SelenideElement accept =
                $("div.tbcx-pw-cookie-consent__actions button.primary");

        accept.click();
    }
}
