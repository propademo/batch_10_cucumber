package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pageClass.RegistrationPage;
import utility.CommonUtility;

import java.io.IOException;
import java.util.List;


public class RegistrationTest{

    RegistrationPage obj = new RegistrationPage(BaseClass.getDriver());



   @When("User enters username")
   public void User_enter_username() throws IOException {
obj.enterUserName();
//CommonUtility.screenShot();
   }
    @When("User enters first name")
    public void user_enters_first_name() throws IOException {
    obj.enterFirstName();
        //CommonUtility.screenShot();
    }

    @When("User enters last name")
    public void user_enters_last_name() {
obj.enterLastName();

    }

    @When("User enters email")
    public void user_enters_email() {
obj.userEntersEmail();
    }

    @When("User enters password")
    public void user_enters_password() {
obj.userEntersPassword();
    }

    @When("User enters confirm password")
    public void user_enters_confirm_password() {
obj.enterConfirmPassword();
    }

    @When("User select types")
    public void user_select_types() throws InterruptedException {
obj.selectType();
    }

    @When("User select country")
    public void user_select_country() throws InterruptedException {
obj.selectCountry();
    }
    @When("User click on registration button")
    public void user_click_on_registration_button() throws InterruptedException {
obj.clickRegisterButton();
    }
    @Then("Verify that user receive a confirmation massage")
    public void verify_that_user_receive_a_confirmation_massage() {

    }


}
