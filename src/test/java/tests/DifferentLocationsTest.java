package tests;

import data.LocationsDataProvider;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

@Epic("TBC Bank")
@Feature("Checking locations with mybatis")
public class DifferentLocationsTest extends BaseTest {

    @Story("User inputs location and gets results")
    @Severity(SeverityLevel.NORMAL)
    @Test(dataProvider = "locationsFlow", dataProviderClass = LocationsDataProvider.class)
    public void testLocations(String area, int expectedMinResults) {
        commonSteps.goToLocations();

        locationsSteps.shouldBeOpened();
        locationsSteps.searchDesiredLocation(area);

        int actualResults = locationsSteps.getResultsCount();

        Assert.assertTrue(actualResults >= expectedMinResults);
    }
}