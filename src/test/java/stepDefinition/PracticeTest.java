package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageClass.PracticePage;
import pageClass.RegistrationPage;
import utility.CommonUtility;

public class PracticeTest {

    PracticePage obj = new PracticePage(BaseClass.getDriver());

    @Given("radio option 1 got Autoselected")
    public void radio_option_1_got_Autoselected() {
        obj.radioOp1AutoSelect();
    }


    @When("user selects radio option2")
    public void user_selects_radio_option2() throws InterruptedException {
        obj.radioOp2();
        Thread.sleep(3000);
    }

    @Then("radio option1 got deselected")
    public void radioOptionGotDeselected() {
        obj.verifyDeselectOnRadio1();
    }

    @Then("user selects radio option3")
    public void user_selects_radio_option3() {
        obj.radioOp3();


    }

    @Then("radio option2 got deselected")
    public void radioOptionGotDeseleted() {
        obj.verifyDeselectOnRadio2();
    }

    @When("user selects dropdown option1")
    public void user_selects_dropdown_option1() {

        obj.dropdownOp1();

    }

    @When("user selects dropdown option2")
    public void user_selects_dropdown_option2() {

        obj.dropdownOp2();
    }

    @Then("user selects dropdown option3")
    public void user_selects_dropdown_option3() {

        obj.dropdownOp3();

    }

    @When("user checks checkbox1")
    public void user_checks_checkbox1() {
        obj.check_cb1();

    }

    @Then("checkbox1 should be selected")
    public void checkbox1_should_be_selected() {
        obj.verifyCheck_cb1();
    }

    @When("user unchecks checkbox1")
    public void user_unchecks_checkbox1() throws InterruptedException {
        obj.uncheck_cb1();
    }

    @Then("checkbox1 should be deselcted")
    public void checkbox1_should_be_deselcted() throws InterruptedException {
        obj.verifyUncheck_cb1();
    }

    @When("user checks checkbox2")
    public void user_checks_checkbox2() {
        obj.check_cb2();

    }

    @Then("checkbox2 should be selelcted")
    public void checkbox2_should_be_selelcted() {
        obj.verifyCheck_cb2();
    }


    @Then("user unchecks checkbox2")
    public void user_unchecks_checkbox2() throws InterruptedException {
        obj.uncheck_cb2();
    }


    @Then("checkbox2 should be deselected")
    public void checkbox2_should_be_deselected() {
        obj.verifyUncheck_cb2();
    }


    @Then("user mouse hovers")
    public void user_mouse_hovers() {

        obj.mouse_hover();
    }


    @When("user enters name for alert")
    public void user_enters_name_for_alert() {
        obj.alert_name();
    }

    @When("user clicks tryIt button for alert and verify the text")
    public void user_clicks_tryit_button_for_alert_and_verify_the_text() {

        obj.clickTryItAlertBtnVerifyTextAccept();
    }



    @Then("user clicks confirm button for alert and verify the text")
    public void user_clicks_confirm_button_for_alert_and_verify_the_text() {

        obj.confirmAlertBtnVerifyTextAccept();
    }
    @Then("user select cancel to dismiss the alert")
    public void userSelectCancelToDismissTheAlert() {
        obj.selectCancelAlert();
    }


    @When("user clicks click here button for wait")
    public void user_clicks_click_here_button_for_wait() {

        obj.clickhere_wait_btn();
    }


    @When("user checks checkbox and wait for click button to appear")
    public void user_checks_checkbox_and_wait_for_click_button_to_appear() {
        obj.checkbox_wait_btn();


    }


    @When("user clicks Open Window button to open new window")
    public void user_clicks_open_window_button_to_open_new_window() {


        obj.open_new_window_btn();
    }
    @Then("verify a text in the new windows")
    public void verifyATextInTheNewWindows() {
obj.verifyTextInNewWindow();
    }

    @Then("verify that user returns to first window")
    public void verifyThatUserReturnsToFirstWindow() {
       obj.returnFirstWindow();

    }


    @Then("user clicks on clickit button to display element")
    public void user_clicks_on_clickit_button_to_display_element() {

        obj.diplay_element_btn();
    }
    @When("user click on Accounts")
    public void userClickOnAccounts() throws InterruptedException {
       obj.clickOnAccounts();
    }

    @When("user login using valid credential")
    public void userLoginUsingValidCredential() {

    }

    @Then("a text of login successful and account number should be displayed")
    public void aTextOfLoginSuccessfulAndAccountNumberShouldBeDisplayed() {

    }


}
