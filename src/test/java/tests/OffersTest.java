package tests;

import data.OffersDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OffersTest extends BaseTest{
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
