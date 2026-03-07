package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import org.testng.annotations.*;
import steps.*;
import utils.CookiesUtils;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

import static data.Constants.BASE_URL;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;

    protected BrowserContext context;
    protected Page page;

    protected CommonSteps commonSteps;
    protected LocationsSteps locationsSteps;
    protected CurrencySteps currencySteps;
    protected BusinessSteps businessSteps;
    protected LoanSteps loanSteps;
    protected CalculatorSteps calculatorSteps;
    protected OffersSteps offersSteps;


    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Execution started on " + LocalDateTime.now());
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        System.out.println("Execution ended on " + LocalDateTime.now());
    }

    @Parameters({"browser"})
    @BeforeClass(alwaysRun = true)
    public void beforeClass(@Optional("chromium") String browserName) {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        playwright = Playwright.create();

        BrowserType browserType = switch (browserName.toLowerCase()) {
            case "firefox" -> playwright.firefox();
            case "webkit" -> playwright.webkit();
            default -> playwright.chromium();
        };

        browser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(headless));
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(Method method) {

        System.out.println("Test method - " + method.getName() + " started on " + LocalDateTime.now());
        context = browser.newContext();

        page = context.newPage();
        page.navigate(BASE_URL);
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        CookiesUtils.openBaseAndAcceptCookies(page);

        commonSteps = new CommonSteps(page);
        locationsSteps = new LocationsSteps(page);
        currencySteps = new CurrencySteps(page);
        businessSteps = new BusinessSteps(page);
        loanSteps = new LoanSteps(page);
        calculatorSteps = new CalculatorSteps(page);
        offersSteps = new OffersSteps(page);

    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        if (context != null) {
            context.close();
            context = null;
            page = null;
        }
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
        System.out.println("Test class execution finished on " + LocalDateTime.now());
    }
}