package tests;

import base.BaseClass;
import org.testng.annotations.Test;
import pages.RecruitmentPage;

public class RecruitmentTest extends BaseClass {
    @Test(priority = 2, dependsOnMethods = "tests.LoginTest.loginTest")
    public void verifyRecruitmentTest(){

        RecruitmentPage RP = new RecruitmentPage(driver);
        RP.RecruitmentPageclick();
         RP.selectCheckboxByValue("3");
    }

}
