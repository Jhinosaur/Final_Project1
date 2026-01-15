package tests;

import org.testng.annotations.Test;
import steps.CommonSteps;
import steps.LocationsSteps;

import static data.Constants.CHARGALI;
import static data.Constants.CHAVCHAVADZE;

public class LocationByInputTest extends BaseTest {

    @Test
    public void locationByInput() {

        CommonSteps commonSteps = new CommonSteps();
        LocationsSteps locationsSteps = new LocationsSteps();

        commonSteps.goToLocations();

        locationsSteps.shouldBeOpened();

        locationsSteps.searchDesiredLocation(CHARGALI);

        locationsSteps.searchDesiredLocation(CHAVCHAVADZE);
    }
}
