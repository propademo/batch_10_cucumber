package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v137.page.model.Screenshot;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pageClass.LoginPage;
import pageClass.RegistrationPage;
import utility.CommonUtility;

import java.io.IOException;
import java.time.Duration;

public class LoginTest extends CommonUtility {

    LoginPage obj = new LoginPage (BaseClass.getDriver());




@When("user enters username")
public void user_enters_username() throws IOException {
 obj.enterUserName();
screenShot();
}
@And("user enters password")
public void user_enters_password(){
 obj.enterPassword();


}


@And("user click on login Button")
    public void user_click_on_login_Button(){
  obj.clickLogin();

}

@Then("user should be redirected to the profile page")
public void  user_should_be_redirected_to_the_profile_page(){
obj.verifyProfilePage();

}


    @When("user enters valid or invalid {string} and {string}")
    public void userEntersValidOrInvalidAnd(String username, String password) throws InterruptedException {
obj.enterValidOrInvalidUserName(username);
obj.enterValidOrInvalidPassword(password);
 Thread.sleep(5000);

    }



    @Then("verify that user receive an error {string}")
    public void verifyThatUserReceiveAnError(String message) {
        //String actualMessage = obj.errorMessage();
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(obj.errorMessage(), message);
        //Assert.assertEquals(obj.errorMessage(), message);
        System.out.println("Hello");
    }
}
