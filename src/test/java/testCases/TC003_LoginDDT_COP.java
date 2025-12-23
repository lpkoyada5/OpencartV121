package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;   // <-- your custom class with @DataProvider

public class TC003_LoginDDT_COP extends BaseClass {

    @Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)
    public void verify_loginDDT(String email, String pwd, String exp) {
        logger.info("***** Started TC003_LoginDDT *****");

        try {
            // Home Page
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            // Login Page
            LoginPage lp = new LoginPage(driver);
            lp.setEmail(email);
            lp.setPassword(pwd);
            lp.clickLogin();

            // My Account Page
            MyAccountPage macc = new MyAccountPage(driver);
            boolean targetPage = macc.isMyAccountPageExists();

            if (exp.equalsIgnoreCase("Valid")) {
                Assert.assertTrue(targetPage, "Login should succeed for valid data");
                if (targetPage) {
                    macc.clickLogout();
                }
            } else if (exp.equalsIgnoreCase("Invalid")) {
                Assert.assertFalse(targetPage, "Login should fail for invalid data");
                if (targetPage) {
                    macc.clickLogout();
                }
            }

        } catch (Exception e) {
            logger.error("Exception during test execution", e);
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }

        logger.info("*** Finished TC003_LoginDDT *************");
    }
}