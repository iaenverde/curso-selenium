import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PruebaLoginSegura {
    static void main() {
        WebDriver navegador = new ChromeDriver();
        WebDriverWait espera = new WebDriverWait(navegador, Duration.ofSeconds(10));
        try {
            navegador.get("https://practica.iaenverde.com/login");
            WebElement usuario = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("usuario")));
            usuario.clear();
            usuario.sendKeys("alumno");
            WebElement contrasena = navegador.findElement(By.id("contrasena"));
            contrasena.clear();
            contrasena.sendKeys("verde123");
            espera.until(ExpectedConditions.elementToBeClickable(By.id("boton-entrar"))).click();
            WebElement saludo = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("saludo")));
            if (saludo.getText().equals("Bienvenido, alumno")) {
                System.out.println("Pasó: entró al sistema");
            } else {
                System.out.println("Falló: " + saludo.getText());
            }
            espera.until(ExpectedConditions.elementToBeClickable(By.id("boton-salir"))).click();
            espera.until(ExpectedConditions.urlToBe("https://practica.iaenverde.com/login"));
            System.out.println("Sesión cerrada");
        } catch (TimeoutException e) {
            System.out.println("Falló: se acabó el tiempo, y no apareció lo que esperaba");
        } catch (NoSuchElementException e) {
            System.out.println("Falló: no encontré un elemento");
        } finally {
            navegador.quit();
        }
    }
}
