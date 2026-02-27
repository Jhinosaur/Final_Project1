package data;

import data.LocationMapper;
import data.LocationTestCase;
import data.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;
import org.testng.annotations.DataProvider;

import java.util.List;

public class LocationsDataProvider {

    @DataProvider(name = "locationsFlow")
    public static Object[][] locationsFromDatabase() {

        SqlSession session = MyBatisUtil.getSession();
        LocationMapper mapper = session.getMapper(LocationMapper.class);

        List<LocationTestCase> testCases = mapper.getAllLocationTests();

        Object[][] data = new Object[testCases.size()][2];

        for (int i = 0; i < testCases.size(); i++) {
            data[i][0] = testCases.get(i).getArea();
            data[i][1] = testCases.get(i).getExpectedMinResults();
        }

        session.close();
        return data;
    }
}