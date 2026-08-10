package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AddNewUserPage;
import pages.AdminManagementPage;
import pages.LoginPage;

public class AddNewUserTest extends BaseTest {

    String username = "Tamara6";
    String password = "yasser112";
    String confirmPassWord = "yasser112";


    @Test
    public void shouldAllowAdminToAddNewUser() {
        LoginPage login = new LoginPage(driver);
        login.fillForm("Admin", "admin123");

        AdminManagementPage adminManagement = new AdminManagementPage(driver);
        AddNewUserPage addNewUser = new AddNewUserPage(driver);

    // Navigate to Admin and open Add user
        adminManagement.clickAdmin();
        String employeeName = adminManagement.getEmployeeName();
        adminManagement.clickAdd();

    // Create User
        addNewUser.createUser(employeeName,username,password,confirmPassWord);

    // 1. User was created successfully
       Assert.assertTrue(addNewUser.getSuccessMessage().contains("Success\nSuccessfully Saved"));

    // Logout
       addNewUser.logOut();

    // Login with the newly created user
       login.fillForm(username,password);

    // 2. Login successful
       Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));

    // 3. Admin is displayed in the orange header bar
       adminManagement.clickAdmin();
       Assert.assertTrue(adminManagement.isAdminDisplayed());

    }
}