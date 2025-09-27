package sec3Assertion;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestHardAssertion {

    WebDriver driver;

    @BeforeTest
    public void setup() {
        //WebDriver Initialization
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }

    @Test

    public void successfullLogin(){

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String expectedUrl= "https://www.saucedemo.com/inventory.htmll";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(expectedUrl,actualUrl,"URL Not match");

//        //AssertNotEquals
//        //Assert.assertNotEquals(expectedUrl,actualUrl,"URL Match");
//        WebElement text = driver.findElement(By.xpath("//span[@class='title']"));
//        //AssertTrue
//       // Assert.assertTrue(text.isDisplayed());
//        //AssertFalse
//        Assert.assertFalse(text.isDisplayed());

        System.out.println("✅ All soft assertions executed — not stopped in the middle!");


    }

}
