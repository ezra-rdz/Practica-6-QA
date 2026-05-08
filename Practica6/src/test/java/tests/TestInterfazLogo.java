package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class TestInterfazLogo {
    WebDriver driver;
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }
    @Test
    public void testVisibilidadLogo() {
        boolean logo = driver.findElement(By.className("login_logo")).isDisplayed();
        Assert.assertTrue(logo, "El logo no es visible en el login");
    }
    @AfterMethod
    public void tearDown() { driver.quit(); }
}
