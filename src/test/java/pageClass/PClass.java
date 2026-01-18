package pageClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utility.CommonUtility;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class PClass {
    WebDriver driver;
    WebDriverWait wait;

    public PClass(WebDriver driver){

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By radio_op1 = By.xpath("//input[@id='exampleRadios1']");
    By radio_op2 = By.xpath("//input[@id='exampleRadios2']");
    By radio_op3 = By.xpath("//input[@id='exampleRadios3']");

    By dropdown = By.xpath("//select[@class='form-control']");

    By checkbox1 = By.xpath("//input[@id='defaultCheck1']");
    By checkbox2 = By.xpath("//input[@id='defaultCheck2']");

    By hoverbutton = By.xpath("//button[contains(@class,'dropdown-toggle')]");
    By dropdownMenu = By.xpath("//div[contains(@class,'dropdown-menu')]");

    By inputBox = By.xpath("//input[@id='inputArea']");
    By alertButton = By.xpath("//button[@id='alertBtn']");
    By confirmButton = By.xpath("//button[@id='confirmBtn']");

    By clickHereButton = By.xpath("//button[@onclick='showData()']");
    By displayTxtBox = By.xpath("//p[@id='demoPara']");

    By checkButton = By.xpath("//button[@id='checkBtn']");
    By checkbox3 = By.xpath("//input[@id='checkme']");

    By openWindowBtn = By.xpath("//button[@onclick='openWindow()']");

    By clickItButton = By.xpath("//div[contains(text(),'click it')]");
    By displayElement = By.xpath("//div[normalize-space(text())='upright solutions']");





    public void radioOp1() {
        CommonUtility.elementToBeVisible(radio_op1,10);
        driver.findElement(radio_op1).click();
        Assert.assertTrue(driver.findElement(radio_op1).isSelected(), "Radio option 1 is not selected!");
    }

    public void radioOp2() {
        driver.findElement(radio_op2).click();
        Assert.assertTrue(driver.findElement(radio_op2).isSelected(), "Radio option 2 is not selected!");
    }

    public void radioOp3() {
        driver.findElement(radio_op3).click();
        Assert.assertTrue(driver.findElement(radio_op3).isSelected(), "Radio option 3 is not selected!");
    }

    public void dropdownOp1() {
        CommonUtility.elementToBeVisible(dropdown,10);

        Select dd_option = new Select(driver.findElement(dropdown));
        dd_option.selectByVisibleText("Option 1");
        Assert.assertEquals(dd_option.getFirstSelectedOption().getText(), "Option 1", "Dropdown option mismatch!");
    }

    public void dropdownOp2() {
        Select dd_option = new Select(driver.findElement(dropdown));
        dd_option.selectByVisibleText("Option 2");
        Assert.assertEquals(dd_option.getFirstSelectedOption().getText(), "Option 2", "Dropdown option mismatch!");
    }

    public void dropdownOp3() {
        Select dd_option = new Select(driver.findElement(dropdown));
        dd_option.selectByVisibleText("Option 3");
        Assert.assertEquals(dd_option.getFirstSelectedOption().getText(), "Option 3", "Dropdown option mismatch!");
    }

    public void check_cb1() {
        CommonUtility.elementToBeVisible(checkbox1,10);

        driver.findElement(checkbox1).click();
        Assert.assertTrue(driver.findElement(checkbox1).isSelected(), "Checkbox1 should be selected!");
    }

    public void check_cb2() {
        driver.findElement(checkbox2).click();
        Assert.assertTrue(driver.findElement(checkbox2).isSelected(), "Checkbox2 should be selected!");
    }

    public void uncheck_cb1() {
        driver.findElement(checkbox1).click();
        Assert.assertFalse(driver.findElement(checkbox1).isSelected(), "Checkbox1 is selected!");
    }

    public void uncheck_cb2() {
        driver.findElement(checkbox2).click();
        Assert.assertFalse(driver.findElement(checkbox2).isSelected(), "Checkbox2 is selected!");
    }

    public void mouse_hover() {

        CommonUtility.elementToBeVisible(hoverbutton,10);

        WebElement btn = driver.findElement(hoverbutton);
        new Actions(driver).moveToElement(btn).pause(Duration.ofMillis(300)).perform();
        WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownMenu));
        Assert.assertTrue(menu.isDisplayed(), "Dropdown menu did not appear on mouse hover!");
    }

    public void alert_name() {
        CommonUtility.elementToBeVisible(inputBox,10);

        driver.findElement(inputBox).clear();
        driver.findElement(inputBox).sendKeys("Tabrezir");
    }

    public void tryit_alert_btn() {
        driver.findElement(alertButton).click();
        wait.until(ExpectedConditions.alertIsPresent());
        String myAlertText1 = driver.switchTo().alert().getText();
        driver.switchTo().alert().accept();
        String expectedAlertText1 = "Hello Tabrezir, share this practice page and share your knowledge";
        Assert.assertEquals(myAlertText1, expectedAlertText1, "Alert message did not match!");
    }

    public void alert_name_reEnter() {
        driver.findElement(inputBox).clear();
        driver.findElement(inputBox).sendKeys("Shopnil");
    }

    public void confirm_alert_btn() {
        driver.findElement(confirmButton).click();
        wait.until(ExpectedConditions.alertIsPresent());
        String myAlertText2 = driver.switchTo().alert().getText();
        driver.switchTo().alert().accept();
        String expectedAlertText2 = "Hello Shopnil, Are you sure you want to confirm?";
        Assert.assertEquals(myAlertText2, expectedAlertText2, "Alert message did not match!");
    }

    public void clickhere_wait_btn() {
        CommonUtility.elementToBeVisible(clickHereButton,15);

        driver.findElement(clickHereButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(displayTxtBox));
        String displayText = driver.findElement(displayTxtBox).getText();
        Assert.assertFalse(displayText.isEmpty(), "Display text is not visible");
    }

    public void checkbox_wait_btn() {

        CommonUtility.elementToBeVisible(checkbox3,15);
        boolean isActiveBefore = driver.findElement(checkButton).isEnabled();
        Assert.assertFalse(isActiveBefore, "Button is Active");

        driver.findElement(checkbox3).click();
        boolean isChecked3 = driver.findElement(checkbox3).isSelected();
        if (!isChecked3){driver.findElement(checkbox3).click();}
        Assert.assertTrue(isChecked3, "Checkbox3 should be selected!");

        wait.until(ExpectedConditions.elementToBeClickable(checkButton));
        boolean isActiveAfter = driver.findElement(checkButton).isEnabled();
        Assert.assertTrue(isActiveAfter, "Button is InActive");

    }

    public void open_new_window_btn() {
        CommonUtility.elementToBeVisible(openWindowBtn,15);
        driver.findElement(openWindowBtn).click();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        List<String> windowList = new ArrayList<String>(driver.getWindowHandles());
        driver.switchTo().window(windowList.get(1));
        String actualTitle = driver.getTitle();
        String expectedTitle = "Home - Upright Tech Solutions";
        Assert.assertEquals(actualTitle, expectedTitle, "Title did not match!");
        // Optionally close child: driver.close(); driver.switchTo().window(windowList.get(0));
    }

    public void diplay_element_btn() {
        CommonUtility.elementToBeVisible(clickItButton,10);
        driver.findElement(clickItButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(displayElement));
        Assert.assertTrue(driver.findElement(displayElement).isDisplayed(), "Element is not visible");
    }













}
