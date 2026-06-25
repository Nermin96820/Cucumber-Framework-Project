package Steps;

import Utils.CommonMethods;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import Utils.CommonMethods;
import Utils.ConfigReader;

public class LoginSteps extends CommonMethods {


    @Given("user is able to access HRMS application")
    public void user_is_able_to_access_hrms_application() {
    }
    @When("user enters valid admin username and empty password")
    public void user_enters_valid_admin_username_and_empty_password() {
        sendText(ConfigReader.read("userName"), loginPage.usernameField);
        sendText((""),loginPage.passwordField);

    }
    @When("user enters empty username and valid password")
    public void user_enters_empty_username_and_valid_password() {
        sendText((""), loginPage.usernameField);
        sendText(ConfigReader.read("passWord"),loginPage.passwordField);
    }


    @When("user enters valid admin username and password")
    public void user_enters_valid_admin_username_and_password() {

        sendText(ConfigReader.read("userName"), loginPage.usernameField);
        sendText(ConfigReader.read("passWord"),loginPage.passwordField);

    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {

        click(loginPage.loginButton);
    }


    @Then("user is able to log in Successfully")
    public void user_is_able_to_log_in_successfully() {
        System.out.println("Test passed");
    }

    @When("user enters invalid admin username and password")
    public void user_enters_invalid_admin_username_and_password() {
        sendText("hrm_123", loginPage.usernameField);
        sendText("Hrm_user", loginPage.passwordField);
    }

    @Then("user is able to see {string} Error message")
    public void user_is_able_to_see_error_message(String string) {
        Assert.assertTrue(loginPage.ErrormessageLoc.isDisplayed());
            String Message = loginPage.ErrormessageLoc.getText();
            Assert.assertEquals("Required",Message);
        }

    @Then("user is able to see error message")
    public void user_is_able_to_see_error_message() {
        Assert.assertTrue(loginPage.errorMessageLoc.isDisplayed());
        String actualMessage = loginPage.errorMessageLoc.getText();
        Assert.assertEquals("Invalid credentials", actualMessage);
    }
}