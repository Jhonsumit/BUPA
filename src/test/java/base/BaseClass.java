package base;

import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;
public class BaseClass {

    protected static WebDriver driver;   // ⭐ static
    protected static ConfigReader config;

    @BeforeSuite
    public void setup() {

        config = new ConfigReader();

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(config.getUrl());

        System.out.println("Browser Started");
    }

    @AfterSuite
    public void tearDown() {

        if(driver != null){
            //  driver.quit();
            System.out.println("Browser Closed");
        }
    }
}

