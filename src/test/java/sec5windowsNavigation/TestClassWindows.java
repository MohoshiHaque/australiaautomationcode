package sec5windowsNavigation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestClassWindows {

    WebDriver driver;


    @BeforeTest
    public void setup() throws InterruptedException {
        //WebDriver Initialization
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        //Browser Maximize
        driver.manage().window().maximize();

        Thread.sleep(3000);
        driver.navigate().refresh();

        //Specific Dimension
        driver.manage().window().setSize(new Dimension(800,600));

    }

    @Test

    public void login(){
        System.out.println("Mohoshi");
    }




}
