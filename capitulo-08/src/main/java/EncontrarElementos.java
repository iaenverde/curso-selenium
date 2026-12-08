import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EncontrarElementos {
    static void main() {
        WebDriver navegador = new ChromeDriver();
        navegador.get("https://practica.iaenverde.com/formulario");
        WebElement porId = navegador.findElement(By.id("campo-nombre"));
        WebElement porName = navegador.findElement(By.name("nombre"));
        WebElement porXpath = navegador.findElement(By.xpath("//input[@id='campo-nombre']"));
        WebElement porCss = navegador.findElement(By.cssSelector("input#campo-nombre"));
        revisar("id", porId);
        revisar("name", porName);
        revisar("xpath", porXpath);
        revisar("css", porCss);
        navegador.quit();
    }

    static void revisar(String como, WebElement campo) {
        String ayuda = campo.getDomAttribute("placeholder");
        if (ayuda.equals("Escribe tu nombre")) {
            System.out.println(como + ": Sí encontré el campo Nombre");
        } else {
            System.out.println(como + ": No es el campo Nombre");
        }
    }
}
