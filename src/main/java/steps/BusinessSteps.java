package steps;

import pages.BusinessPage;

import static com.codeborne.selenide.Condition.*;
import static data.Constants.DETAILS;

public class BusinessSteps extends CommonSteps{

    private final CommonSteps commonSteps = new CommonSteps();
    private final BusinessPage businessPage = new BusinessPage();

    public BusinessSteps goToPosTerminals() {

        commonSteps
                .hoverForBus()
                .clickPayments();

        businessPage.posTerminalsButtons
                .filter(visible)
                .findBy(text(DETAILS))
                .scrollIntoView("{block:'center'}")
                .shouldBe(visible, enabled)
                .click();

        return this;
    }
}
