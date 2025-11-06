package pckg;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.core.IsNot.not;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Alert;
import org.openqa.selenium.Keys;
import java.util.*;
import java.net.MalformedURLException;
import java.net.URL;
public class AbcdTest {
  private WebDriver driver;
  private Map<String, Object> vars;
  JavascriptExecutor js;
  @Before
  public void setUp() {
    driver = new ChromeDriver();
    js = (JavascriptExecutor) driver;
    vars = new HashMap<String, Object>();
  }
  @After
  public void tearDown() {
    driver.quit();
  }
  @Test
  public void abcd() {
    driver.get("https://stage.admin.danti.deals.techfriar.xyz/login");
    driver.manage().window().setSize(new Dimension(1222, 790));
    driver.findElement(By.name("email")).sendKeys("info@danti.com");
    driver.findElement(By.name("password")).sendKeys("Admin123,.");
    driver.findElement(By.cssSelector(".ant-input-password-icon")).click();
    driver.findElement(By.cssSelector(".ant-btn")).click();
    driver.findElement(By.cssSelector("input:nth-child(1)")).click();
    driver.findElement(By.cssSelector("input:nth-child(1)")).sendKeys("1");
    driver.findElement(By.cssSelector("input:nth-child(3)")).sendKeys("2");
    driver.findElement(By.cssSelector("input:nth-child(5)")).sendKeys("3");
    driver.findElement(By.cssSelector("input:nth-child(7)")).sendKeys("4");
    driver.findElement(By.cssSelector(".ant-btn")).click();
  }
}
