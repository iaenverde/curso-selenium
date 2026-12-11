import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LlenarFormulario {
    static void main() {
        WebDriver navegador = new ChromeDriver();
        navegador.get("https://practica.iaenverde.com/formulario");
        WebElement nombre = navegador.findElement(By.id("campo-nombre"));
        nombre.sendKeys("Rodrigo");
        WebElement correo = navegador.findElement(By.id("campo-correo"));
        correo.sendKeys("rodrigo@ejemplo.com");
        WebElement contrasena = navegador.findElement(By.name("contrasena"));
        contrasena.sendKeys("Verde123");
        WebElement casilla = navegador.findElement(By.id("campo-acepto"));
        casilla.click();
        WebElement enviar = navegador.findElement(By.cssSelector(".boton-enviar"));
        enviar.click();
        WebElement aviso = navegador.findElement(By.id("mensaje"));
        String texto = aviso.getText();
        System.out.println(texto);
        if (texto.equals("¡Recibido! Gracias, Rodrigo.")) {
            System.out.println("Pasó");
        } else {
            System.out.println("Falló");
        }
        navegador.quit();
    }
}
