package sec1locators;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestLocators {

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
    public void loginSauceDemo() {


//        driver.findElement(By.cssSelector(".input_error")).sendKeys("Bug resistance");
//
//        //css with ID
//
//        driver.findElement(By.cssSelector("#user-name")).sendKeys("Mohoshi");
//
//        //css with attibute value
//
//        driver.findElement(By.cssSelector("[name='password']")).sendKeys("12345");

        //Multiple elements
        driver.findElement(By.cssSelector("input[@type='text'].input_error")).sendKeys("Mohoshi");


    }


}
