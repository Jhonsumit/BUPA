package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class Leavepage extends BasePage {

    public Leavepage(WebDriver driver) {

        super(driver);
    }
    @FindBy(xpath = "//span[text()='Leave']")
    WebElement leaveTab;

    public void clickLeave() {

        wait.until(ExpectedConditions.elementToBeClickable(leaveTab));
        leaveTab.click();
        System.out.println("Leave Clicked Successfully");
    }
}
