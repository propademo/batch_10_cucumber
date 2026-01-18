package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.Given;
import pageClass.MainMenu;
import pageClass.PracticePage;

import java.time.Duration;

public class BackgroundStep {
    MainMenu obj = new MainMenu(BaseClass.getDriver());

    @Given("User should be in the registration page")
    public void User_should_be_in_the_registration_page() throws InterruptedException {
        //BaseClass.getDriver().get("https://uprightforum.tech/registration");
        obj.nevagateToRegistration();

    }

    @Given("user is in the login page")
    public void user_is_in_the_login_page() throws InterruptedException {
        //BaseClass.getDriver().get("https://uprightforum.tech/login");
        obj.clickOnImageforLogin();
    }

    @Given("user is in the practice page")
    public void user_is_in_the_practice_page() {
    obj.clickOnPractice();
        //BaseClass.getDriver().get("https://uprightforum.tech/practice");

    }

}
