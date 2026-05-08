package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class TestInterfazBotonLogin {
    WebDriver driver;
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }
    @Test
    public void testBotonHabilitado() {
        boolean boton = driver.findElement(By.id("login-button")).isEnabled();
        Assert.assertTrue(boton, "El botón de login debería estar habilitado");
    }
    @AfterMethod
    public void tearDown() { driver.quit(); }
}
