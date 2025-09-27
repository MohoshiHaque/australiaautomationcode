package sec4synchronization;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestWaitExplicit {


    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void setup() {
        //WebDriver Initialization
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

        //Create an object for explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Test

    public void explicitWait(){

        //driver.findElement(By.id("user-name")).sendKeys("standard_user");
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-namee")));
        username.sendKeys("standard_user");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

    }

}
