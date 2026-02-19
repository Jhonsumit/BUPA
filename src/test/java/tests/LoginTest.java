package tests;

import base.BaseClass;
import org.testng.annotations.Test;
import pages.LoginPage;


public class LoginTest extends BaseClass {

    @Test(priority = 1)
    public void loginTest() {

        LoginPage login = new LoginPage(driver);

            login.login(
                config.getUsername(),
                config.getPassword()

        );


    }
}

