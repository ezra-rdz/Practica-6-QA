package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class TestPositivoAgregarCarrito {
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
    public void testAgregarProducto() {
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        String contador = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(contador, "1");
    }
    @AfterMethod
    public void tearDown() { driver.quit(); }
}
