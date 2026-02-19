package pages;

import base.BaseClass;
import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RecruitmentPage extends BasePage {

    public RecruitmentPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//span[text()='Recruitment']")
    WebElement recruitmentClick;


    public void RecruitmentPageclick() {
        wait.until(ExpectedConditions.elementToBeClickable(recruitmentClick));
        recruitmentClick.click();
        System.out.println("Clicked Recruitment");
    }

    public void selectCheckboxByValue(String value) {

        By checkboxIcon = By.xpath(
                "//input[@type='checkbox' and @value='" + value + "']/following-sibling::i"
        );

        try {
            WebElement element = wait.until(
                    ExpectedConditions.elementToBeClickable(checkboxIcon)
            );
            element.click();

        } catch (Exception e) {

            WebElement checkbox = driver.findElement(
                    By.xpath("//input[@type='checkbox' and @value='" + value + "']")
            );

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", checkbox);
        }
    }
}
