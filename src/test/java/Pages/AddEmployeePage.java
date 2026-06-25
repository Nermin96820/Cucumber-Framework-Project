package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Utils.CommonMethods;

public class AddEmployeePage extends CommonMethods {

    @FindBy(xpath = "//*[@name='firstName']")
    public WebElement firstNameloc;

    @FindBy(xpath = "//*[@name='lastName']")
    public WebElement lastNameloc;

    @FindBy(xpath = "//*[@name='middleName']")
    public WebElement middleNameloc;

    @FindBy(xpath = "//*[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
    public WebElement saveButton;
    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    public WebElement IDButton;
    @FindBy(xpath = "//span[text()='Required']")
    public WebElement RequiredMessage;
    @FindBy(xpath = "//a[text()='Employee List']")
    public WebElement Listlocator;
    @FindBy(xpath = "(//input[@placeholder='Type for hints...'])[1]")
    public WebElement SearchNameLocator;
    @FindBy(xpath = "//button[@type='submit']")
    public WebElement SearchButton;
    @FindBy(xpath = "//div[text()='EMP-123654']")
    public WebElement Idlocator;
    @FindBy(xpath = "//div[text()='Isaac ms']")
    public WebElement firstNamelocator;
    @FindBy(xpath = "//div[text()='Jacob']")
    public WebElement lastNamelocator;
    @FindBy(xpath = "//a[text()='Add Employee']")
    public WebElement addEmployeeButton;
    @FindBy(xpath = "//li[@class='oxd-main-menu-item-wrapper'][2]")
    public WebElement PimOption;


    public AddEmployeePage(){
        //the code we write will be automatically called when you create an object
        //page factory we use to initialise all the elements we use from selenium and the driver is
        PageFactory.initElements(driver,this);
    }

}
