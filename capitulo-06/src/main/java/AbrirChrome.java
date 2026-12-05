import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbrirChrome {
    static void main() {
        WebDriver navegador = new ChromeDriver();
        navegador.get("https://practica.iaenverde.com/formulario");
        navegador.quit();
    }
}
