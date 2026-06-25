package Steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Pages.AddEmployeePage;
import Utils.CommonMethods;
import Utils.ExcelReader;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class AddEmployeeSteps extends CommonMethods {

    AddEmployeePage addEmployeePage = new AddEmployeePage();

    @When("user clicks on add employee option")
    public void user_clicks_on_add_employee_option() {
        click(addEmployeePage.addEmployeeButton);
    }

    @When("user enters employee first name and middle name and last name")
    public void user_enters_employee_first_name_and_middle_name_and_last_name() {

        sendText("Isaac", addEmployeePage.firstNameloc);
        sendText("ms", addEmployeePage.middleNameloc);
        sendText("Jacob", addEmployeePage.lastNameloc);

    }

    @When("user clicks on save button")
    public void user_clicks_on_save_button() {
        click(AddEmployeePage.addEmployeePage.saveButton);
    }

    @Then("user is able to see employee added successfully")
    public void user_is_able_to_see_employee_added_successfully() {
        System.out.println("employee added succesfully");
    }


    @When("user enters employee value for firstname , middlename and lastname and save the employees.")
    public void user_enters_employee_value_for_firstname_middlename_and_lastname_and_save_the_employees
            (io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
        List<Map<String, String>> employeeData = dataTable.asMaps();

        //we are using for each loop to get the data from the list of maps and we are sending the data to the web elements and saving the
        // employee and then again clicking on add employee option to add another employee
        for (Map<String, String> employee : employeeData) {
            WebElement firstNameloc = driver.findElement(By.xpath("//*[@name='firstName']"));
            WebElement middleNameloc = driver.findElement(By.xpath("//*[@name='middleName']"));
            WebElement lastNameloc = driver.findElement(By.xpath("//*[@name='lastName']"));

            sendText(employee.get("firstname"), firstNameloc);
            sendText(employee.get("middlename"), middleNameloc);
            sendText(employee.get("lastname"), lastNameloc);

            WebElement saveButton = driver.findElement(By.xpath("//*[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']"));
            click(saveButton);

            Thread.sleep(2000);
            WebElement addEmpOption = driver.findElement(By.xpath("(//*[text()='Add Employee'])[1]"));
            click(addEmpOption);
            Thread.sleep(2000);
        }
    }


    @Then("user is able to login successfully")
    public void user_is_able_to_login_successfully() {
        System.out.println("Employee Add Successfuly");
    }

    @When("user clicks on PIM option")
    public void user_clicks_on_pim_option() {
        click(addEmployeePage.PimOption);
    }

    @When("user enters employee {string} and {string} and {string} values and ID")
    public void user_enters_employee_and_and_values_and_id(String string, String string2, String string3) {
        sendText("Isaac", addEmployeePage.firstNameloc);
        sendText("ms", addEmployeePage.middleNameloc);
        sendText("Jacob", addEmployeePage.lastNameloc);
        sendText("EMP-123654", addEmployeePage.IDButton);
    }

    @When("user enters employee first name and middle name but Cancel last name")
    public void user_enters_employee_first_name_and_middle_name_but_cancel_last_name() {
        sendText("Mariam", addEmployeePage.firstNameloc);
        sendText("ms", addEmployeePage.middleNameloc);

    }

    @Then("user is able to see error message called required")
    public void user_is_able_to_see_error_message_called_required() {
        Assert.assertTrue(addEmployeePage.RequiredMessage.isDisplayed());
        String Message = addEmployeePage.RequiredMessage.getText();
        Assert.assertEquals("Required",Message);
        System.out.println("This is The Correct Message");
    }
    @When("user click on employee list and search by Name")
    public void user_click_on_employee_list_and_search_by_name() {
        click(addEmployeePage.Listlocator);
        sendText("Isaac", addEmployeePage.SearchNameLocator);
    }
    @When("user clicks on Search button")
    public void user_clicks_on_search_button() {
        click(addEmployeePage.SearchButton);
    }
    @Then("user is able to see  the employee added successfully")
    public void user_is_able_to_see_the_employee_added_successfully() {
        Assert.assertTrue(addEmployeePage.Idlocator.isDisplayed());
        String Message = addEmployeePage.Idlocator.getText();
        Assert.assertEquals("EMP-123654",Message);
        Assert.assertTrue(addEmployeePage.firstNamelocator.isDisplayed());
        String Message2 = addEmployeePage.firstNamelocator.getText();
        Assert.assertEquals("Isaac ms",Message2);
        Assert.assertTrue(addEmployeePage.lastNamelocator.isDisplayed());
        String Message3 = addEmployeePage.lastNamelocator.getText();
        Assert.assertEquals("Jacob",Message3);
        System.out.println("Employee added Successfully");
    }
}