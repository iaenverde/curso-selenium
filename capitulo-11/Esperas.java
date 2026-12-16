import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Esperas {
    static void main() {
        WebDriver navegador = new ChromeDriver();
        navegador.get("https://practica.iaenverde.com/esperas");
        WebDriverWait espera = new WebDriverWait(navegador, Duration.ofSeconds(10));
        espera.until(ExpectedConditions.invisibilityOfElementLocated(By.id("aviso-temporal")));
        WebElement botonTarde = espera.until(ExpectedConditions.elementToBeClickable(By.id("boton-tarde")));
        botonTarde.click();
        navegador.findElement(By.id("boton-aparecer")).click();
        WebElement mensaje = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje-aparecido")));
        System.out.println(mensaje.getText());
        navegador.findElement(By.id("boton-estado")).click();
        espera.until(ExpectedConditions.textToBe(By.id("estado-proceso"), "Terminado"));
        System.out.println("El proceso terminó");
        navegador.quit();
    }
}
