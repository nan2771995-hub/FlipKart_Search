package base;

import org.testng.annotations.BeforeSuite;

import org.openqa.selenium.WebDriver;

import utils.ConfigManager;

public class BaseTest{
    protected WebDriver driver;
    protected String url;
    @BeforeSuite
    public void setUp(){
        // get baseUrl from environment based properties
        url = ConfigManager.get("baseUrl");
    }
    protected void launchApplication(){
        driver.get(url);
    }
}