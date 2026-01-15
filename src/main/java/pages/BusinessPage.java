package pages;

import com.codeborne.selenide.ElementsCollection;

import static com.codeborne.selenide.Selenide.$$;

public class BusinessPage extends CommonPage{
    public final ElementsCollection posTerminalsButtons =
            $$("a[href*='business/payment-systems/pos-terminals'] button");
}
