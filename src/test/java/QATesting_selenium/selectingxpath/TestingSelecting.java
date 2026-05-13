package QATesting_selenium.selectingxpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * Combined Selenium-XPath Homework Assignments
 * 
 * Assignment 1: Use XPath with @id attribute to locate a UI element and click it.
 * Assignment 2: Use XPath with @name attribute to locate a UI element and click it.
 * Assignment 3: Use XPath with @class attribute to locate a UI element and click it.
 *
 * Target site: https://www.saucedemo.com/ (Swag Labs)
 */
public class TestingSelecting {

    public final static String BASE_URL = "https://www.saucedemo.com/";

    private WebDriver driver;

    // XPath selectors
    private static final String USERNAME_BY_ID_XPATH    = "//input[@id='user-name']";
    private static final String PASSWORD_BY_NAME_XPATH  = "//input[@name='password']";
    private static final String LOGIN_BY_CLASS_XPATH    = "//input[@class='submit-button btn_action']";

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL);
    }


    // ASSIGNMENT 1 – Locate element by "Id" attribute using XPath
    @Test(priority = 1)
    public void assignment01_IdAttribute_Click() {
        WebElement userNameField = driver.findElement(By.xpath(USERNAME_BY_ID_XPATH));
        userNameField.click();
        
        userNameField.sendKeys("standard_user");
    }


     //SSIGNMENT 2 – Locate element by "Name" attribute using XPath
    @Test(priority = 2)
    public void assignment02_NameAttribute_Click() {
        WebElement passwordField = driver.findElement(By.xpath(PASSWORD_BY_NAME_XPATH));
        passwordField.click();
        passwordField.sendKeys("secret_sauce");
    }

     // ASSIGNMENT 3 – Locate element by "Class" attribute using XPath*/
    @Test(priority = 3)
    public void assignment03_ClassAttribute_Click() {
        WebElement loginButton = driver.findElement(By.xpath(LOGIN_BY_CLASS_XPATH));
        loginButton.click();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
