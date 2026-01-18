package pageClass;

import config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utility.CommonUtility;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static config.BaseClass.driver;

public class PracticePage {

    WebDriver driver;
    //WebDriverWait wait;
    Actions action;
    Select dd_option;

    public PracticePage(WebDriver driver) {
        this.driver = driver;
        this.action = new Actions(driver);
        //this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    By radio1Path = By.xpath(" //input[@id='exampleRadios1']");
    By radio2Path = By.xpath(" //input[@id='exampleRadios2']");
    By radio3Path = By.xpath(" //input[@id='exampleRadios3']");

    By dropDownpath = By.xpath("//select[@class='form-control']");

    By CheckboxExample1Path = By.xpath(" //input[@id='defaultCheck1']");
    By CheckboxExample2Path = By.xpath(" //input[@id='defaultCheck2']");

    By hoverButtonPath = By.xpath("//button[contains(@class,'dropdown-toggle')]");
    By dropdownMenu = By.xpath("//div[contains(@class,'dropdown-menu')]");


    By clickHereButton = By.xpath("//button[@onclick='showData()']");
    By displayTxtBox = By.xpath("//p[@id='demoPara']");


    By waitsPath = By.xpath(" //button[@id='checkBtn']");
    By waitExamplePath = By.xpath(" //input[@id='checkme']");

    By openWindowBtn = By.xpath("//button[@onclick='openWindow()']");

    By clickItButton = By.xpath("//div[contains(text(),'click it')]");
    By displayElement = By.xpath("//div[normalize-space(text())='upright solutions']");

    public void radioOp1AutoSelect() {
        CommonUtility.elementToBeVisible(radio1Path, 10);
        driver.findElement(radio1Path).click();
        Assert.assertTrue(driver.findElement(radio1Path).isSelected(), "Radio option 1 is not selected!");

    }

    public void radioOp2() {
        driver.findElement(radio2Path).click();
        Assert.assertTrue(driver.findElement(radio2Path).isSelected(), "Radio option 2 is not selected!");
    }

    public void verifyDeselectOnRadio1() {
        Boolean radio_op1_selected = driver.findElement(radio1Path).isSelected();
        Assert.assertEquals(radio_op1_selected, false);
    }

    public void radioOp3() {
        driver.findElement(radio3Path).click();
        Assert.assertTrue(driver.findElement(radio3Path).isSelected(), "Radio option 3 is not selected!");
    }

    public void verifyDeselectOnRadio2() {
        Boolean radio_op2_selected = driver.findElement(radio2Path).isSelected();
        Assert.assertEquals(radio_op2_selected, false);
    }

    public void dropdownOp1() {
        dd_option = new Select(driver.findElement(dropDownpath));
        dd_option.selectByVisibleText("Option 1");
        String selectedOption1 = dd_option.getFirstSelectedOption().getText();
        System.out.println("Selected option: " + selectedOption1);
        Assert.assertEquals(selectedOption1, "Option 1", "Dropdown option mismatch!");


    }

    public void dropdownOp2() {
        dd_option.selectByVisibleText("Option 2");
        String selectedOption2 = dd_option.getFirstSelectedOption().getText();
        System.out.println("Selected option: " + selectedOption2);
        Assert.assertEquals(selectedOption2, "Option 2", "Dropdown option mismatch!");

    }

    public void dropdownOp3() {
        dd_option.selectByVisibleText("Option 3");
        String selectedOption3 = dd_option.getFirstSelectedOption().getText();
        System.out.println("Selected option: " + selectedOption3);
        Assert.assertEquals(selectedOption3, "Option 3", "Dropdown option mismatch!");

    }

    public void check_cb1() {
        driver.findElement(CheckboxExample1Path).click();

        //Assert.assertEquals(isChecked1, true, "Checkbox1 should be selected!");
    }

    public void verifyCheck_cb1() {
        boolean isChecked1 = driver.findElement(CheckboxExample1Path).isSelected();
        Assert.assertEquals(isChecked1, true, "Checkbox1 should be selected!");

    }

    public void uncheck_cb1() throws InterruptedException {
        driver.findElement(CheckboxExample1Path).click();
        Assert.assertFalse(driver.findElement(CheckboxExample1Path).isSelected(), "Checkbox1 is selected!");
        CommonUtility.elementToBeVisible(CheckboxExample1Path, 20);
        Thread.sleep(5000);
    }

    public void verifyUncheck_cb1() throws InterruptedException {
        Assert.assertFalse(driver.findElement(CheckboxExample1Path).isSelected(), "Checkbox1 is selected!");

    }


    public void check_cb2() {
        driver.findElement(CheckboxExample2Path).click();
        //boolean isChecked2 = driver.findElement(CheckboxExample2Path).isSelected();
        //Assert.assertEquals(isChecked2, true, "Checkbox2 should be selected!");
    }

    public void verifyCheck_cb2() {
        boolean isChecked2 = driver.findElement(CheckboxExample2Path).isSelected();
        Assert.assertEquals(isChecked2, true, "Checkbox2 should be selected!");
    }


    public void uncheck_cb2() {

        driver.findElement(CheckboxExample2Path).click();
        Assert.assertFalse(driver.findElement(CheckboxExample2Path).isSelected(), "Checkbox2 is selected!");
    }

    public void verifyUncheck_cb2() {

        Assert.assertFalse(driver.findElement(CheckboxExample2Path).isSelected(), "Checkbox2 is selected!");
    }


    public void mouse_hover() {
        CommonUtility.elementToBeVisible(hoverButtonPath, 10);
        WebElement mouseHoverElement = driver.findElement(hoverButtonPath);
        action.moveToElement(mouseHoverElement).build().perform();

    }
//.................................Alert...................................

    By enterNamePath = By.xpath(" //input[@id='inputArea']");
    By alertTryItPath = By.xpath(" //button[@id='alertBtn']");
    By alertConfirmPath = By.xpath(" //button[@id='confirmBtn']");

    public void alert_name() {
        CommonUtility.elementToBeVisible(enterNamePath, 10);
        //driver.findElement(enterNamePath).clear();
        driver.findElement(enterNamePath).sendKeys("Propa");
    }

    public void clickTryItAlertBtnVerifyTextAccept() {
        driver.findElement(alertTryItPath).click();
        CommonUtility.alertTobePresent(10);
        String myActualAlertText1 = driver.switchTo().alert().getText();
        String expectedAlertText1 = "Hello Propa, share this practice page and share your knowledge";
        Assert.assertEquals(myActualAlertText1, expectedAlertText1, "Alert message did not match!");
        driver.switchTo().alert().accept();

    }

    public void confirmAlertBtnVerifyTextAccept() {
        driver.findElement(alertConfirmPath).click();
        CommonUtility.alertTobePresent(5);
        String myAlertText2 = driver.switchTo().alert().getText();
        CommonUtility.elementToBeVisible(alertConfirmPath, 10);
        String expectedAlertText2 = "Hello Propa, Are you sure you want to confirm?";
        Assert.assertEquals(myAlertText2, expectedAlertText2, "Alert message did not match!");
    }

    public void selectCancelAlert() {
        driver.switchTo().alert().dismiss();
    }

    public void clickhere_wait_btn() {

        CommonUtility.elementToBeVisible(waitsPath, 10);
        driver.findElement(waitsPath).click();
        // wait.until(ExpectedConditions.visibilityOfElementLocated(displayTxtBox));
        String displayText = driver.findElement(displayTxtBox).getText();
        Assert.assertFalse(displayText.isEmpty(), "Display text is not visible");
    }

    public void checkbox_wait_btn() {
        CommonUtility.elementToBeVisible(waitExamplePath, 15);
        boolean isActiveBefore = driver.findElement(waitsPath).isEnabled();
        Assert.assertFalse(isActiveBefore, "Button is Active");
        driver.findElement(waitExamplePath).click();
        boolean isChecked3 = driver.findElement(waitExamplePath).isSelected();
        if (!isChecked3) {
            driver.findElement(waitExamplePath).click();
        }
        Assert.assertTrue(isChecked3, "Checkbox3 should be selected!");
        CommonUtility.elementToBeClickable(waitExamplePath, 15);
        //wait.until(ExpectedConditions.elementToBeClickable(waitsPath));
        boolean isActiveAfter = driver.findElement(waitsPath).isEnabled();
        Assert.assertTrue(isActiveAfter, "Button is InActive");
    }


    String firstWindowId;
    By homeSearchPath = By.xpath("//input[@name='s']");
    By returnFirstWindowPath = By.xpath("//div[@id = 'expander']");


    public void open_new_window_btn() {
        firstWindowId = driver.getWindowHandle();
        System.out.println(" First Window Id =" + firstWindowId);
        driver.findElement(openWindowBtn).click();

    }

    public void verifyTextInNewWindow() {
        Set<String> multipleWindowID = driver.getWindowHandles();
        for (String m : multipleWindowID) {
            if (!m.equals(firstWindowId)) {
                driver.switchTo().window(m);


            }

        }
        driver.findElement(homeSearchPath).sendKeys("Java");

        driver.findElement(homeSearchPath).sendKeys(Keys.ENTER);

    }


    public void returnFirstWindow() {
        driver.switchTo().window(firstWindowId);
        driver.findElement(returnFirstWindowPath).click();

    }

    public void diplay_element_btn() {
        CommonUtility.elementToBeVisible(clickItButton, 10);
        driver.findElement(clickItButton).click();
        //wait.until(ExpectedConditions.visibilityOfElementLocated(displayElement));
        Assert.assertTrue(driver.findElement(displayElement).isDisplayed(), "Element is not visible");
    }

//-------------------Frame-------------------//
    By accountPath = By.linkText("Account");
By framePath = By.xpath("//iframe[@src = 'https://uprightautomation.online/']");
    public void clickOnAccounts() throws InterruptedException {
       // driver.switchTo().frame(0);
        driver.switchTo().frame(driver.findElement(framePath));
        WebElement accountElements =driver.findElement(accountPath);
        Thread.sleep(10000);
        action.moveToElement(accountElements ).build().perform();
CommonUtility.elementToBeVisible(accountPath,10);
        //driver.switchTo().defaultContent();// If we want to exit from iframe


    }





}