import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BotonTapado {
    static void main() {
        WebDriver navegador = new ChromeDriver();
        WebDriverWait espera = new WebDriverWait(navegador, Duration.ofSeconds(10));
        navegador.get("https://practica.iaenverde.com/errores");
        espera.until(ExpectedConditions.invisibilityOfElementLocated(By.id("capa-tapa")));
        espera.until(ExpectedConditions.elementToBeClickable(By.id("boton-tapado"))).click();
        System.out.println("Clic en el botón tapado");
        navegador.quit();
    }
}
