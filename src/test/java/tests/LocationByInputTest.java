package tests;

import io.qameta.allure.*;
import org.testng.annotations.Test;

import static data.Constants.CHARGALI;
import static data.Constants.CHAVCHAVADZE;

@Epic("TBC Bank")
@Feature("Location By Input")
public class LocationByInputTest extends BaseTest {

    @Story("User searches for locations by input")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void locationByInput() {
        commonSteps.goToLocations();

        locationsSteps.shouldBeOpened();

        locationsSteps.searchDesiredLocation(CHARGALI);
        locationsSteps.searchDesiredLocation(CHAVCHAVADZE);
    }
}