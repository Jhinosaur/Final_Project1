package tests;

import data.LocationsDataProvider;
import org.testng.annotations.Test;


import static org.testng.Assert.assertTrue;

public class DifferentLocationsTest extends BaseTest {


    @Test(
            dataProvider = "locationsFlow",
            dataProviderClass = LocationsDataProvider.class
    )
    public void locationsAtmsFlow(String city, String tabTextGeo) {

        commonSteps
                .hoverForMe()
                .clickLocations();

        locationsSteps.shouldBeOpened();
        locationsSteps.selectCity(city);
        locationsSteps.clickTab(tabTextGeo);
        locationsSteps.shouldHaveResults();

        assertTrue(
                locationsSteps.locationsPage.cards.size() > 0,
                "No results found for city=" + city + ", tab=" + tabTextGeo
        );
    }
}
