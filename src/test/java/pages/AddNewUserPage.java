package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class AddNewUserPage extends BasePage {

//CTOR
    public AddNewUserPage(WebDriver driver) {
        super(driver);
    }

// LOCATORS
  private final By userRoleListLocator = By.cssSelector("form[class=\"oxd-form\"] div[class=\"oxd-form-row\"] div[class=\"oxd-grid-item oxd-grid-item--gutters\"]:nth-child(1) div[class=\"oxd-select-text oxd-select-text--active\"]");
  private final By statusListLocator = By.cssSelector("form[class=\"oxd-form\"] div[class=\"oxd-form-row\"] div[class=\"oxd-grid-item oxd-grid-item--gutters\"]:nth-child(3) div[class=\"oxd-select-text oxd-select-text--active\"]");
  private final By employeeNameLocator = By.cssSelector("input[placeholder=\"Type for hints...\"]");
  private final By userNameLocator = By.cssSelector("form[class=\"oxd-form\"] div[class=\"oxd-form-row\"] div[class=\"oxd-grid-item oxd-grid-item--gutters\"]:nth-child(4) input[class=\"oxd-input oxd-input--active\"]");
  private final By passwordLocator = By.cssSelector("div[class=\"oxd-grid-item oxd-grid-item--gutters user-password-cell\"] input[class=\"oxd-input oxd-input--active\"]");
  private final By confirmPasswordLocator = By.cssSelector("div[class=\"oxd-form-row user-password-row\"] div[class=\"oxd-grid-item oxd-grid-item--gutters\"] input[class=\"oxd-input oxd-input--active\"]");
  private final By saveBtnLocator = By.cssSelector("button[class=\"oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space\"]");
  private final By usernameDropDownLocator = By.cssSelector("p[class=\"oxd-userdropdown-name\"]");
  private final By successMessageLocator = By.cssSelector("div[class=\"oxd-toast oxd-toast--success oxd-toast-container--toast\"]");
  private final By logOutLocator = By.cssSelector("a[href=\"/web/index.php/auth/logout\"]");


//ACTIONS

    public void selectUserRole(){
        Actions actions= new Actions(driver);
        wait.until(ExpectedConditions.elementToBeClickable(userRoleListLocator)).click();
        actions.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();

    }

    public void selecStatusOption(){
        Actions actions = new Actions(driver);
        wait.until(ExpectedConditions.elementToBeClickable(statusListLocator)).click();
        actions.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
    }

    public void enterEmloyeeName(String employeeName) {

        WebElement employeeInput = wait.until(ExpectedConditions.visibilityOfElementLocated(employeeNameLocator));
        employeeInput.click();
        employeeInput.sendKeys(employeeName);
        Actions actions = new Actions(driver);
        actions.pause(Duration.ofSeconds(3)).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
    }


    public void fillUserName(String userName){
        driver.findElement(userNameLocator).sendKeys(userName);
    }

    public void fillPassword(String password) {
        driver.findElement(passwordLocator).sendKeys(password);
    }

    public void fillConfirmPassword(String confirmPassword){
        driver.findElement(confirmPasswordLocator).sendKeys(confirmPassword);
    }

    public void createUser(String employeeName, String userName , String password , String confirmPassword){
        selectUserRole();
        selecStatusOption();
        enterEmloyeeName(employeeName);
        fillUserName(userName);
        fillPassword(password);
        fillConfirmPassword(confirmPassword);

       wait.until(ExpectedConditions.elementToBeClickable(saveBtnLocator)).click();
      // wait.until(ExpectedConditions.urlContains("https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers"));

    }

    public String getSuccessMessage(){
       return
            wait.until(ExpectedConditions.presenceOfElementLocated(successMessageLocator)).getText();

    }

    public void logOut(){
        wait.until(ExpectedConditions.elementToBeClickable(usernameDropDownLocator)).click();
        driver.findElement(logOutLocator).click();
    }


}
