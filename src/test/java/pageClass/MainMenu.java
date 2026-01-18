package pageClass;

import config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

//import static config.BaseClass.getDriver;

public class MainMenu {
    WebDriver driver;
    Actions action;

    public MainMenu (WebDriver driver) {
        this.driver = driver;
        this.action = new Actions(driver);
    }

    By homePath = By.xpath("//a[text() = 'Home']");
    By classNotePath = By.linkText("Class Notes");
    By massagePath = By.xpath("//a[text() = 'Massage']");
    By membersPath = By.xpath("//a[text() = 'Members']");
    By noticesPath = By.xpath("//a[text() = 'Notices']");
    By profilePath = By.linkText("Profile");
    By practicePath = By.linkText("Practice");
    By blogsPath = By.linkText("Blogs");
    By helpPath = By.xpath("//a[text() = 'Help']");
    By schedulingPath = By.xpath("//a[text() = 'Scheduling']");
    By login = By.xpath("//i[@class = 'fas fa-user' ]");
    By Registration = By.xpath("//a[text() = 'Registration']");
//Registration


    public void clickOnHome() {
        driver.findElement(homePath).click();


    }
    public void hoverOverOnClassNote() {
        WebElement classNoteElement = driver .findElement(classNotePath);
        action. moveToElement(classNoteElement).build() . perform() ;
    }

    public void clickOnMassage() {
        driver.findElement(massagePath).click();


    }
    public void hoverOverOnMembers() {
        WebElement membersElement = driver .findElement(membersPath);
        action. moveToElement(membersElement).build() . perform() ;
    }


    public void clickOnNotice() {
        driver.findElement(noticesPath).click();


    }

    public void clickOnProfile() {
        driver.findElement(profilePath).click();


    }

    public void clickOnPractice() {
        driver.findElement(practicePath).click();


    }
    public void hoverOverOnBlogs() {
        WebElement blogElement = driver .findElement(blogsPath);
        action. moveToElement(blogElement).build() . perform() ;
    }


    public void clickOnHelp() {
        driver.findElement(helpPath).click();


    }
    public void clickOnScheduling() {
        driver.findElement(schedulingPath).click();


    }
    public void clickOnImageforLogin() {
        driver.findElement(login).click();
    }


        public void nevagateToRegistration() {
            clickOnImageforLogin();
            driver.findElement(Registration).click();
        }


}