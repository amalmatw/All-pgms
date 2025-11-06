package gpt;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UntaskLoginTests {
	
	
	WebDriver driver;
    String baseUrl = "https://manage.untask.com/login"; // Replace with actual login URL

    @BeforeTest
    public void setup()
    {
    	WebDriverManager.chromedriver().setup();
    	ChromeOptions c=new ChromeOptions();
    	c.addArguments("--remote-allow-origins=*");
    	driver = new ChromeDriver(c);
    }
    @BeforeClass
    public void setUp01() {
        
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @Test(priority = 1)
    public void verifyLogoPresence() {
        WebElement logo = driver.findElement(By.xpath("//*[@class='authLayout_pageHeader__mIuhH']/a/img"));
        Assert.assertTrue(logo.isDisplayed());
    }

    @Test(priority = 2)
    public void verifyEmailFieldPresence() {
        WebElement emailField = driver.findElement(By.name("emailID"));
        Assert.assertTrue(emailField.isDisplayed());
    }

    @Test(priority = 3)
    public void verifyPasswordFieldPresence() {
        WebElement passwordField = driver.findElement(By.name("passwordID"));
        Assert.assertTrue(passwordField.isDisplayed());
    }

    @Test(priority = 4)
    public void loginWithEmptyFields() {
        driver.findElement(By.cssSelector("button[type='button']")).click();
        WebElement error = driver.findElement(By.cssSelector(".error-message"));
        Assert.assertTrue(error.isDisplayed());
    }

    @Test(priority = 5)
    public void loginWithInvalidEmailFormat() {
        driver.findElement(By.name("emailID")).sendKeys("user@");
        driver.findElement(By.name("passwordID")).sendKeys("test123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        WebElement error = driver.findElement(By.cssSelector(".email-error"));
        Assert.assertTrue(error.isDisplayed());
    }

    @Test(priority = 6)
    public void loginWithValidCredentials() {
        driver.findElement(By.name("email")).clear();
        driver.findElement(By.name("password")).clear();
        driver.findElement(By.name("email")).sendKeys("test@example.com");
        driver.findElement(By.name("password")).sendKeys("correctpassword");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

//    @AfterClass
//    public void tearDown() {
//        driver.quit();
 //   }
}


