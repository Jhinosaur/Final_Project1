package tests;

import data.OffersDataProvider;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("TBC Bank")
@Feature("Offer Filters")
public class OffersTest extends BaseTest{

    @Story("User filters offers by different labels")
    @Severity(SeverityLevel.CRITICAL)
    @Test(dataProvider = "offersFilters", dataProviderClass = OffersDataProvider.class)
    public void offersFilterTest(String filterLabel) {

        offersSteps.openOffersPage();

        int beforeCount = offersSteps.getOffersCount();

        offersSteps.selectFilterByLabel(filterLabel);

        int afterCount = offersSteps.getOffersCount();

        Assert.assertTrue(afterCount >= 0);
        Assert.assertNotEquals(beforeCount, afterCount,
                "Filtering did not change results");
    }
}
