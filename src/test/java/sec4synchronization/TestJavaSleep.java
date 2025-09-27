package sec4synchronization;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestJavaSleep {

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

    public void sauceDemoLogin() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        Thread.sleep(3000); //Code run pause

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        Thread.sleep(3000);

        driver.findElement(By.id("login-button")).click();


    }

}
