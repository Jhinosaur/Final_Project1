package tests;

import org.testng.annotations.Test;
import steps.BusinessSteps;
import steps.PosOrderSteps;

import static data.Constants.INVALID;

public class PosTerminalPaymentTest extends BaseTest{
    @Test
    public void shouldShowErrorsForInvalidPosOrderForm() {

        new BusinessSteps()
                .goToPosTerminals();

        new PosOrderSteps()
                .hoverPosCard()
                .clickBlueButton()
                .switchToNewTab()
                .typeInvalidIntoFirstField(INVALID)
                .shouldSeeAnyValidationError();
    }
}
