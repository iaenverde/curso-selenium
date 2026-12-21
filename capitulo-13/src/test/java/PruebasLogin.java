import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class PruebasLogin {
    WebDriver navegador;
    WebDriverWait espera;

    @BeforeMethod
    public void abrir() {
        navegador = new ChromeDriver();
        espera = new WebDriverWait(navegador, Duration.ofSeconds(10));
        navegador.get("https://practica.iaenverde.com/login");
    }

    @Test
    public void loginCorrecto() {
        navegador.findElement(By.id("usuario")).sendKeys("alumno");
        navegador.findElement(By.id("contrasena")).sendKeys("verde123");
        navegador.findElement(By.id("boton-entrar")).click();
        WebElement saludo = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("saludo")));
        Assert.assertEquals(saludo.getText(), "Bienvenido, alumno");
        Assert.assertTrue(navegador.getCurrentUrl().contains("bienvenida"));
    }

    @Test
    public void loginConClaveMala() {
        navegador.findElement(By.id("usuario")).sendKeys("alumno");
        navegador.findElement(By.id("contrasena")).sendKeys("verde999");
        navegador.findElement(By.id("boton-entrar")).click();
        String mensaje = navegador.findElement(By.id("error-login")).getText();
        Assert.assertEquals(mensaje, "Usuario o contraseña incorrectos.");
    }

    @AfterMethod
    public void cerrar() {
        navegador.quit();
    }
}
