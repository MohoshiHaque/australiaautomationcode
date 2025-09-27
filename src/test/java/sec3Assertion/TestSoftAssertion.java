package sec3Assertion;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestSoftAssertion {

    WebDriver driver;
    SoftAssert soft;

    @BeforeTest
    public void setup() {
        //WebDriver Initialization
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void loginWithSoftAssert() {

        // Step 1 - Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

//        //Case-1
//        String expectedTitle = "Swag Labs";
//        String actualTitle = driver.findElement(By.className("app_logo")).getText();
//        soft.assertEquals(actualTitle, expectedTitle, "Page Title is incorrect");
//
//        //Case-2
//        String expectedUrl="https://www.saucedemo.com/inventory.html";
//        String actualURL= driver.getCurrentUrl();
//        soft.assertEquals(expectedUrl,actualURL,"URL does not macth");
//
//        System.out.println("Mohoshi Class");
//
//        soft.assertAll();

        String actualTitle = driver.findElement(By.className("app_logo")).getText();
        soft.assertEquals(actualTitle, "Swags Labs", "Page title is incorrect"); // Intentional fail

        String currentUrl = driver.getCurrentUrl();
        soft.assertTrue(currentUrl.contains("inventory"), "URL does not contain 'inventory'"); // Likely pass

        String menuText = driver.findElement(By.id("react-burger-menu-btn")).getText();
        soft.assertEquals(menuText, "Open Menu", "Menu button text is wrong"); // Intentional fail

        System.out.println("✅ All soft assertions executed — not stopped in the middle!");

        // Step 3 - Final assertAll to report all failures together
        soft.assertAll();
    }

}
