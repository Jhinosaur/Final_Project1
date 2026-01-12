package tests;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.*;
import steps.CommonSteps;
import steps.LocationsSteps;
import utils.CookiesUtils;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class BaseTest {

    public CommonSteps commonSteps;
    public LocationsSteps locationsSteps;

    @BeforeSuite
    public void config() {
        Configuration.timeout = 10000;
        System.out.println("Execution started on " + LocalDateTime.now());
    }

    @AfterSuite
    public void afterExecution() {
        System.out.println("Execution ended on " + LocalDateTime.now());
    }

    @BeforeClass
    public void initializeSteps() {
        commonSteps = new CommonSteps();
        locationsSteps = new LocationsSteps();
    }

    @AfterClass
    public void afterTestFinish() {
        System.out.println("Test class execution finished on " + LocalDateTime.now());
    }

    @BeforeMethod(alwaysRun = true)
    public void startMethod(Method method) {
        System.out.println("Test method - " + method.getName() + " started on " + LocalDateTime.now());
        CookiesUtils.openBaseAndAcceptCookies();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeWebDriver();
    }
}
