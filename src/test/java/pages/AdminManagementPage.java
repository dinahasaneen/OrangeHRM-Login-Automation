package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AdminManagementPage extends BasePage {

    //CTOR
    public AdminManagementPage(WebDriver driver) {
        super(driver);
    }

    //LOCATORS
    private final By adminLocator = By.cssSelector("li[class=\"oxd-main-menu-item-wrapper\"] a[href=\"/web/index.php/admin/viewAdminModule\"]");
    private final By addBtnLocator = By.cssSelector("button[class=\"oxd-button oxd-button--medium oxd-button--secondary\"]");
    private final By adminOrangeBarLocator = By.cssSelector("h6[class=\"oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module\"]");
    private final By employeeNameCellLocator = By.cssSelector("div[class=\"orangehrm-container\"] div[class=\"oxd-table-card\"]:nth-child(2) div[class=\"oxd-table-cell oxd-padding-cell\"]:nth-child(4)");

    //ACTIONS
    public void clickAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(adminLocator)).click();
    }

    public String getEmployeeName() {
        return
                wait.until(ExpectedConditions.visibilityOfElementLocated(employeeNameCellLocator)).getText();
    }

    public void clickAdd() {
        wait.until(ExpectedConditions.elementToBeClickable(addBtnLocator)).click();
    }

    public Boolean isAdminDisplayed() {
        return
                wait.until(ExpectedConditions.visibilityOfElementLocated(adminOrangeBarLocator)).isDisplayed();
    }


}