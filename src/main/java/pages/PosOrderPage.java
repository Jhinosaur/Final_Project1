package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class PosOrderPage extends CommonPage {

    public final SelenideElement posCard =
            $("tbcx-pw-product-card:has(a[href*='/pos/1/1'])");

    public final SelenideElement detailsButton =
            $("tbcx-pw-product-card:has(a[href*='/pos/1/1']) button");

    public final ElementsCollection formInputs =
            $$("form .fields-container mat-form-field input, form .fields-container mat-form-field textarea");

    public final ElementsCollection errors =
            $$("mat-error.mat-mdc-form-field-error");
}
