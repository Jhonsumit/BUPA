package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class fun {

    WebDriver driver;
    @Test
    public void setup()
    {
        driver = new ChromeDriver();
        driver.get("https://www.demoblaze.com/");
        driver.manage().window().maximize();
       List <WebElement> images = driver.findElements(By.tagName("img"));
       System.out.println(images.size());
        }
    }



