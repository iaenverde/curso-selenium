import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class PrimeraPruebaTest {

    @Test
    public void enviaElFormulario() {
        WebDriver navegador = new ChromeDriver();
        navegador.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        try {
            navegador.get("https://www.selenium.dev/selenium/web/web-form.html");
            navegador.findElement(By.name("my-text")).sendKeys("Hola");
            navegador.findElement(By.cssSelector("button")).click();
            String mensaje = navegador.findElement(By.id("message")).getText();
            Assert.assertEquals(mensaje, "Received!");
        } finally {
            navegador.quit();
        }
    }
}
