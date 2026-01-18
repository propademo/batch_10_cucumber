package pageClass;

import config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;


public class LoginPage {
    WebDriver driver;
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    By userNamePath = By.xpath("//input[@id='username-44']");
    By passwordPath = By.xpath("//input[@id='user_password-44']");
    By clickLoginPath = By.xpath("//input[@id='um-submit-btn']");
    By namePath = By.xpath("//span[contains(text(),'Propa Datta')]");
    By errorMessagePath = By.xpath("//div[@id='um-error-for-user_password-44']");

    public void enterUserName(){
        driver.findElement(userNamePath).sendKeys("Demouser");


    }

    public void enterPassword(){
        driver.findElement(passwordPath).sendKeys("Demouser123");


    }

    public void clickLogin(){
        driver.findElement(clickLoginPath).click();


    }

public void verifyProfilePage(){
        String myNameText= BaseClass.getDriver().findElement(namePath).getText();
    System.out.println(myNameText);
    Assert.assertEquals(myNameText,"Propa Datta");
}

public void enterValidOrInvalidUserName(String userName){
    driver.findElement(userNamePath).sendKeys(userName);
}


    public void enterValidOrInvalidPassword(String password){
        driver.findElement(passwordPath).sendKeys(password);
    }

    public String errorMessage(){
        String actualErrorText = BaseClass.getDriver().findElement(errorMessagePath).getText();
        System.out.println(actualErrorText);
        return actualErrorText;
}

}
