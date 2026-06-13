package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;

import java.util.logging.Level;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import utils.DriverManager;
import utils.ConfigManager;

/**
 * Parent class for all test classes.
 * Handles framework-level setup and teardown activities such as:
 * - Loading environment configuration
 * - Browser initialisation
 * - Application lauch
 * - Browser cleanup
 */

public class BaseTest{
    protected WebDriver driver;
    private String url;

    /**
     * Exceutes once before the entire test suite.
     * Loads the application url from environment specific properties file.
     */
    @BeforeSuite
    public void setUp(){
        url = ConfigManager.get("baseUrl");
    }

    @BeforeSuite
    public void clearScreenshots() throws Exception{
        Path screenshotDir = Paths.get("screenshots");
        if(Files.exists(screenshotDir)){
            Files.list(screenshotDir).forEach(path->{
                try{
                    Files.delete(path);
                } catch (Exception e){
                    e.printStackTrace();
                }
            });
        }
    }

    /**
     * Navigates to the application url under test.
     * can be called from individual test classes when required.
     */
    protected void launchApplication(){
        driver.get(url);
    }

    /**
     * Executes before each Test.
     * Configures browser logging, Initialises chromedriver,
     * stores the driver in driver manager for framework-wide access.
     * maximises the browser window
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);
        DriverManager.setDriver(driver);
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void captureLogsOnFailure(){
        LogEntries browserLogs = driver.manage().logs().get(LogType.BROWSER);
        for(LogEntry log : browserLogs){
            System.out.println(log.getMessage());
        }
    }

    /**
     * Executes after each test completion.
     */
    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}