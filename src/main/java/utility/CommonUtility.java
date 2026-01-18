package utility;

import config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class CommonUtility {
    //Screenshoot,Webdriver wait,CaptureScreenshotOnFailure.

    public static void screenShot() throws IOException {
//String testName = obj.getName();
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        System.out.println(timeStamp);
        TakesScreenshot ss = (TakesScreenshot) BaseClass.getDriver();
        File memoryLocation = ss.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(memoryLocation, new File("C:\\Users\\PropaDatta\\IdeaProjects\\cucumber-project\\src\\test\\resources\\ScreenShotFolder" + timeStamp + ".jpeg"));


    }



    public static void elementToBeVisible(By locator, int timestamp) {
        WebDriverWait obj = new WebDriverWait(BaseClass.getDriver(), Duration.ofSeconds(timestamp));
        obj.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));

    }

    public static void elementToBeClickable(By locator, int timestamp) {
        WebDriverWait obj = new WebDriverWait(BaseClass.getDriver(), Duration.ofSeconds(timestamp));
        obj.until(ExpectedConditions.elementToBeClickable(locator));

    }


    public static void alertTobePresent(int timestamp) {
        WebDriverWait wait = new WebDriverWait(BaseClass.getDriver(), Duration.ofSeconds(timestamp));
        wait.until(ExpectedConditions.alertIsPresent());

    }

}