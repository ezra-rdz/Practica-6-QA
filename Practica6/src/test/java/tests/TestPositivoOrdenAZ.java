package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class TestPositivoOrdenAZ {
    WebDriver driver;
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }
    @Test
    public void testOrdenAlfabetico() {
        // Por defecto viene A-Z, validamos el primer item
        String primerItem = driver.findElement(By.className("inventory_item_name")).getText();
        Assert.assertEquals(primerItem, "Sauce Labs Backpack");
    }
    @AfterMethod
    public void tearDown() { driver.quit(); }
}
