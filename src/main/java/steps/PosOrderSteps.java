package steps;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.testng.Assert;
import pages.PosOrderPage;

import java.util.ArrayList;

import static com.codeborne.selenide.Condition.*;

public class PosOrderSteps extends CommonSteps{

    private final PosOrderPage page = new PosOrderPage();

    public PosOrderSteps hoverPosCard() {
        page.posCard
                .scrollIntoView("{block:'center'}")
                .shouldBe(visible)
                .hover();
        return this;
    }

    public PosOrderSteps clickBlueButton() {
        page.detailsButton
                .scrollIntoView("{block:'center'}")
                .shouldBe(visible, enabled)
                .click();
        return this;
    }

    public PosOrderSteps switchToNewTab() {
        Selenide.Wait().until(driver -> driver.getWindowHandles().size() > 1);
        ArrayList<String> handles = new ArrayList<>(Selenide.webdriver().driver().getWebDriver().getWindowHandles());
        Selenide.switchTo().window(handles.get(handles.size() - 1));
        return this;
    }

    public PosOrderSteps typeInvalidIntoFirstField(String invalidValue) {
        SelenideElement first = page.formInputs.get(0);

        first.scrollIntoView("{block:'center'}")
                .shouldBe(visible, enabled)
                .setValue(invalidValue)
                .pressTab();

        return this;
    }

    public PosOrderSteps shouldSeeAnyValidationError() {
        page.errors.first().shouldBe(visible);
        Assert.assertTrue(page.errors.size() > 0, "Expected at least one validation error (mat-error)");
        return this;
    }
}
