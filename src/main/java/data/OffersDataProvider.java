package data;

import org.testng.annotations.DataProvider;

public class OffersDataProvider {
    @DataProvider(name = "offersFilters")
    public static Object[][] offersFilters() {
        return new Object[][]{
                {"შოპინგი"},
                {"განვადება"},
                {"ფასდაკლება"}
        };
    }
}
