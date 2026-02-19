package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {

        super(driver);
    }
    @FindBy(name = "username")
    WebElement txtUsername;

    @FindBy(name = "password")
    WebElement txtPassword;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement btnLogin;

    public DashboardPage login(String user, String pass) {

        wait.until(ExpectedConditions.visibilityOf(txtUsername));
        txtUsername.sendKeys(user);
        txtPassword.sendKeys(pass);
        btnLogin.click();
        System.out.println("Login Successful");
        System.out.println("Login Successful22");
        return new DashboardPage(driver);

    }
    }


