package pageClass;

import config.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utility.CommonUtility;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import static config.BaseClass.getDriver;

public class RegistrationPage {


    WebDriver driver;
    WebDriverWait wait;


    public RegistrationPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    //List<WebElement> inputElements= driver.findElements(By.xpath("//input[@class='form-control']"));
    By userNamePath = By.xpath("//input[@name ='your-username']");
    By firstNamePath = By.xpath("//input[@name ='your-first-name']");
    By lastNamePath = By.xpath("//input[@name ='your-last-name']");
    By emailPath = By.xpath("//input[@name ='your-email']");
    By passwordPath = By.xpath("//input[@name ='your-password']");
    By confirmPasswordPath = By.xpath("//input[@name ='your-confirm-password']");
By selectTypePath = By.xpath("//select[@ id ='your-account-type']");
By selectCountryPath= By.xpath("//span[@ id ='select2-your-country-container']");
By clickRegisterPath = By.xpath("//button[@ class ='btn2 ml-0']");
    public void enterUserName(){
        CommonUtility.elementToBeVisible(userNamePath,10);
    driver.findElement(userNamePath).sendKeys("Demouser");


    }
    public void enterFirstName(){

        driver.findElement(firstNamePath).sendKeys("Demo");

    }

    public void enterLastName(){

        driver.findElement(lastNamePath).sendKeys("user");
    }





   public void userEntersEmail() {
       driver.findElement(emailPath).sendKeys("Demouser@gmail.com");

   }

public void userEntersPassword() {
    driver.findElement(passwordPath).sendKeys("Demouser123");


}
 public void enterConfirmPassword() {
     driver.findElement(confirmPasswordPath).sendKeys("Demouser123");
   }




public void selectType() throws InterruptedException {
    Thread.sleep(5000);
    driver.findElement(selectTypePath).click();
    WebElement accountType= getDriver().findElement(selectTypePath);
    Select obj1 = new Select(accountType);
    obj1.selectByContainsVisibleText("Teacher");


}
    public void selectCountry() throws InterruptedException {
        //Thread.sleep(5000);
        //driver.findElement(selectCountryPath).click();
        JavascriptExecutor obj = (JavascriptExecutor) driver;
        obj.executeScript("window.scrollBy(0,500)");
        WebElement countryDropdown = driver.findElement(selectCountryPath);
        countryDropdown.click();

        // Wait until the search box appears
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input.select2-search__field")));

        // Type the country name
        searchBox.sendKeys("Bangladesh");

        // Press Enter to confirm selection
        searchBox.sendKeys(Keys.ENTER);
        Thread.sleep(5000);



    }
    //public void clickRegistration()  {
       // driver.findElement(clickRegisterPath).click();
  public void clickRegisterButton() throws InterruptedException {
       JavascriptExecutor obj = (JavascriptExecutor) driver;
      obj.executeScript( "window.scrollBy(0,500)");
      driver. findElement(clickRegisterPath).click();

    }

    public void alert() {
        wait.until(ExpectedConditions.alertIsPresent());
        String myAlertText = getDriver().switchTo().alert().getText();
        System.out.println(myAlertText);
        getDriver().switchTo().alert().accept();
        //driver.switchTo().alert().dismiss(); // to cancel the popup
        getDriver().quit();
    }

}
