package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    String userName = "Admin";
    String passWord = "admin123";
    String invalidUsername = "Dina";
    String invalidPassword = "Dina12345";


    @Test(priority = 1)
    public void shouldLogInWithValidData() {
        LoginPage login = new LoginPage(driver);
        login.fillForm(userName, passWord);

        Assert.assertTrue(login.isDashboardDisplayed());
    }

    @Test(priority = 2)
    public void shouldNotLogInWithInValidPassword() {
        LoginPage login = new LoginPage(driver);
        login.fillForm(userName, invalidPassword);

        Assert.assertEquals(login.getInvalidCredentialsMSG(), "Invalid credentials");
    }

    @Test(priority = 3)
    public void shouldNotLoginWithInvalidUsername() {
        LoginPage login = new LoginPage(driver);
        login.fillForm(invalidUsername, passWord);

        Assert.assertEquals(login.getInvalidCredentialsMSG(), "Invalid credentials");
    }

    @Test(priority = 4)
    public void shouldNotLoginWithEmptyPassword() {
        LoginPage login = new LoginPage(driver);
        login.fillForm(userName, "");

        Assert.assertTrue(login.isRequiredMsgDisplayed());
    }

    @Test(priority = 5)
    public void shouldNotLoginWithEmptyUsername() {
        LoginPage login = new LoginPage(driver);
        login.fillForm("", passWord);

        Assert.assertTrue(login.isRequiredMsgDisplayed());
    }

    @Test(priority = 6)
    public void shouldNotLoginWithEmptyUsernameAndPassword() {
        LoginPage login = new LoginPage(driver);
        login.fillForm("", "");

        Assert.assertTrue(login.isRequiredMsgDisplayed());
    }
}
