package tests;

import base.BaseClass;

import org.testng.annotations.Test;
import pages.Leavepage;
public class LeavepageTest extends BaseClass {

    @Test(priority = 2, dependsOnMethods = "tests.LoginTest.loginTest")
    public void leaveTest(){
        Leavepage lp = new Leavepage(driver);
        lp.clickLeave();
    }
}

