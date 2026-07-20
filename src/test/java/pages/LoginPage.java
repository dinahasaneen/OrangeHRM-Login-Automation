package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    //CTOR
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    //LOCATORS

  private final By userNameLocator = By.cssSelector("input[name=\"username\"]");
  private final By passWordLocator = By.cssSelector("input[name=\"password\"]");
  private final By loginBtnLocator = By.cssSelector("button[class=\"oxd-button oxd-button--medium oxd-button--main orangehrm-login-button\"]");
  private final By dashboardLocator = By.cssSelector("h6[class=\"oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module\"]");
  private final By loginErrorMsgLocator = By.cssSelector("div[class=\"oxd-alert-content oxd-alert-content--error\"]");
  private final By requiredMsgLocator = By.cssSelector("span[class=\"oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message\"]");

  //ACTIONS

    public void fillUserName(String userName){
        //driver.findElement(userNameLocator).sendKeys("dina1234");
        wait.until(ExpectedConditions.visibilityOfElementLocated(userNameLocator)).sendKeys(userName);
    }

    public void fillPassword(String passWord){
       // driver.findElement(passWordLocator).sendKeys("123456789");
        wait.until(ExpectedConditions.visibilityOfElementLocated(passWordLocator)).sendKeys(passWord);
    }

    public void fillForm(String userName, String passWord){
        fillUserName(userName);
        fillPassword(passWord);
        driver.findElement(loginBtnLocator).click();
    }

    public Boolean isDashboardDisplayed(){
        return
                wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardLocator)).isDisplayed();

    }
    public String getInvalidCredentialsMSG() {
        return
           // driver.findElement(loginErrorMsgLocator).getText();
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginErrorMsgLocator)).getText();
    }

    public Boolean isRequiredMsgDisplayed(){
        return
                wait.until(ExpectedConditions.visibilityOfElementLocated(requiredMsgLocator)).isDisplayed();
    }
    }


