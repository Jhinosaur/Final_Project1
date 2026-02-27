package tests;

import org.testng.annotations.Test;

import static data.Constants.CHARGALI;
import static data.Constants.CHAVCHAVADZE;

public class LocationByInputTest extends BaseTest {

    @Test
    public void locationByInput() {
        commonSteps.goToLocations();

        locationsSteps.shouldBeOpened();

        locationsSteps.searchDesiredLocation(CHARGALI);
        locationsSteps.searchDesiredLocation(CHAVCHAVADZE);
    }
}