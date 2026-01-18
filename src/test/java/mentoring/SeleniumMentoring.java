package mentoring;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.io.IOException;

public class SeleniumMentoring {
    //alert class
    //action class
    //select class
    //javaScript executor
    WebDriver driver;
    Alert alertObj =driver.switchTo().alert();

    Actions act = new Actions(driver);

    public void selectMethod(){
        WebElement countryDD =driver.findElement(By.xpath());
        Select dropD = new Select(countryDD);

        JavascriptExecutor js= (JavascriptExecutor) driver;




    }

    //page 1 is having windowId 12345
    //page 2 is having windowID 678910
    public void switchWindow(){


        driver.switchTo().window("678910");





    }

    public void screenShot() throws IOException {
     TakesScreenshot  ss =(TakesScreenshot) driver;
        File memoryLocation =ss.getScreenshotAs(OutputType.FILE);
        File targetFile = new File("C:\\screenShot.png");
        FileHandler.copy(memoryLocation,targetFile);








    }

}
