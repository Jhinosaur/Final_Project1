package data;

import org.testng.annotations.DataProvider;

public class LocationsDataProvider {

    @DataProvider(name = "locationsFlow")
    public static Object[][] locationsFlow() {
        return new Object[][]{
                {"თბილისი", "ბანკომატები"},
                {"ბათუმი", "ფილიალები"},
                {"ქუთაისი", "თანხის მიმღები"}
        };
    }
}
