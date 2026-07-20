package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
  public WebDriver driver;

  @BeforeMethod
    public void setUp(){

      ChromeOptions options = new ChromeOptions();
      options.addArguments("incognito");
      driver= new ChromeDriver(options);

      driver.manage().window().maximize();
      driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
  }

  @AfterMethod

    public void finish(){
      driver.quit();
  }
}
