package tests;

import data.LocationsDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class DifferentLocationsTest extends BaseTest {

    @Test(dataProvider = "locationsFlow", dataProviderClass = LocationsDataProvider.class)
    public void testLocations(String area, int expectedMinResults) {
        commonSteps.goToLocations();

        locationsSteps.shouldBeOpened();
        locationsSteps.searchDesiredLocation(area);

        int actualResults = locationsSteps.getResultsCount();

        Assert.assertTrue(actualResults >= expectedMinResults);
    }
}